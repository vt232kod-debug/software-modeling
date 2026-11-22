package ua.ztu.mapz.learning;

import static org.junit.jupiter.api.Assertions.*;
import static ua.ztu.mapz.learning.ReviewState.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.ztu.mapz.common.LanguageCode;

/** Три тести інваріантів: Лаб7 (Z, VDM-SL) і Лаб8 (Alloy). */
class InvariantsTest {
    private static final LanguageCode EN = new LanguageCode("en");
    private static final LanguageCode UK = new LanguageCode("uk");
    private static final Set<ReviewState> SCHEDULED = Set.of(WAITING, DUE, REVIEW, RELEARNING, POSTPONED);

    /** Усі послідовності подій довжини до 6: після кожної події (прийнятої чи відхиленої) інваріанти картки зберігаються. */
    @Test @DisplayName("Інваріант 1: повторень >= 1 у розписанні, повторень = 0 у Нова, стан відхиленої події не змінюється")
    void cardInvariantsOverAllEventSequences() {
        int events = Grade.values().length + 5; // 4 оцінки, час, позначити, видалити, відкласти, продовжити
        int depth = 6;
        long total = 1;
        for (int i = 0; i < depth; i++) total *= events;
        for (long code = 0; code < total; code++) {
            var clock = new MutableClock();
            var word = SavedWord.create("w", "с", "c", EN, UK, clock);
            var card = word.schedule();
            long c = code;
            for (int step = 0; step < depth; step++, c /= events) {
                int e = (int) (c % events);
                var stateBefore = card.state();
                int repsBefore = card.repetitions();
                try {
                    if (e < 4) card.applyAnswer(Grade.values()[e]);
                    else if (e == 4) { clock.advance(Duration.ofMinutes(15)); card.timeElapsed(); }
                    else if (e == 5) word.markKnown();
                    else if (e == 6) card.remove();
                    else if (e == 7) card.postpone();
                    else card.resume();
                } catch (TransitionRejectedException rejected) {
                    assertEquals(stateBefore, card.state(), "відхилена подія не змінює стан, код " + code);
                    assertEquals(repsBefore, card.repetitions());
                }
                assertTrue(card.repetitions() >= 0);
                if (card.state() == NEW) assertEquals(0, card.repetitions());
                if (SCHEDULED.contains(card.state())) {
                    assertTrue(card.repetitions() >= 1, "повторень >= 1 у розписанні, код " + code);
                    assertTrue(card.lastReview().isPresent());
                }
                assertTrue(card.repetitions() >= repsBefore, "повторень не зменшується");
            }
        }
    }

    @Test @DisplayName("Інваріант 2: у словнику немає дублікатів за id і вилучених слів")
    void dictionaryInvariants() {
        var clock = new MutableClock();
        var dictionary = new Dictionary();
        List<SavedWord> added = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            var w = SavedWord.create("w" + i, "с", "c", EN, UK, clock);
            dictionary.addWord(w);
            added.add(w);
        }
        for (int i = 0; i < 20; i += 3) dictionary.removeWord(added.get(i));
        assertEquals(dictionary.size(), dictionary.words().stream().map(SavedWord::id).distinct().count());
        assertTrue(dictionary.words().stream().noneMatch(w -> w.schedule().state() == REMOVED));
        for (int i = 0; i < 20; i++) {
            if (i % 3 == 0) assertEquals(REMOVED, added.get(i).schedule().state());
        }
    }

    @Test @DisplayName("Інваріант 3: ліміт 100 є передумовою додавання, а не інваріантом; відмова не змінює словник")
    void limitIsPreconditionNotInvariant() {
        var clock = new MutableClock();
        var dictionary = new Dictionary();
        for (int i = 0; i < Dictionary.MAX_WORDS; i++) dictionary.addWord(SavedWord.create("w" + i, "с", "c", EN, UK, clock));
        var snapshot = dictionary.words();
        var extra = SavedWord.create("extra", "с", "c", EN, UK, clock);
        assertThrows(WordLimitReachedException.class, () -> dictionary.addWord(extra));
        assertEquals(snapshot, dictionary.words());
        // операції, що не додають слів, працюють на повному словнику: ліміт не блокує стани й видалення
        var first = snapshot.get(0);
        first.schedule().applyAnswer(Grade.GOOD);
        first.markKnown();
        assertEquals(Dictionary.MAX_WORDS, dictionary.size());
        dictionary.removeWord(first);
        assertEquals(Dictionary.MAX_WORDS - 1, dictionary.size());
    }
}
