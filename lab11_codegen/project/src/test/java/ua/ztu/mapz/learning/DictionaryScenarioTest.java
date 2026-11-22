package ua.ztu.mapz.learning;

import static org.junit.jupiter.api.Assertions.*;
import static ua.ztu.mapz.learning.Grade.*;
import static ua.ztu.mapz.learning.ReviewState.*;

import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.ztu.mapz.common.LanguageCode;

/**
 * Сценарні тест-кейси TC20-TC25 (BPMN ЛР10). Черги, сесії й таймера в коді немає (проєктне розширення),
 * тому перевіряється доменна частина кожного сценарію: словник і картки.
 */
class DictionaryScenarioTest {
    private static final LanguageCode EN = new LanguageCode("en");
    private static final LanguageCode UK = new LanguageCode("uk");
    private MutableClock clock;
    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        clock = new MutableClock();
        dictionary = new Dictionary();
    }

    private SavedWord word(int n) {
        return SavedWord.create("word" + n, "слово" + n, "context " + n, EN, UK, clock);
    }

    private void fill(int count) {
        for (int i = 0; i < count; i++) dictionary.addWord(word(i));
    }

    @Test @DisplayName("ТК-20 S1 Ліміт вичерпано")
    void tc20() {
        fill(100);
        var extra = word(100);
        var ex = assertThrows(WordLimitReachedException.class, () -> dictionary.addWord(extra));
        assertTrue(ex.getMessage().contains("100"));
        assertEquals(100, dictionary.size());
        assertFalse(dictionary.words().contains(extra));
        assertEquals(NEW, extra.schedule().state()); // розписання для відхиленого слова не просунуто
    }

    @Test @DisplayName("ТК-21 S2 Збереження 100-го слова")
    void tc21() {
        fill(99);
        var last = word(99);
        dictionary.addWord(last);
        assertEquals(100, dictionary.size());
        assertEquals(NEW, last.schedule().state()); // T0
        assertTrue(dictionary.words().contains(last));
    }

    @Test @DisplayName("ТК-22 S3 Сесія з двома картками")
    void tc22() {
        var a = word(1);
        var b = word(2);
        dictionary.addWord(a);
        dictionary.addWord(b);
        a.schedule().applyAnswer(GOOD); // A у Повторення
        b.schedule().applyAnswer(AGAIN); // B у Чекає
        clock.advance(Duration.ofMinutes(10));
        b.schedule().timeElapsed(); // B у Настав
        int ra = a.schedule().repetitions();
        int rb = b.schedule().repetitions();
        List<SavedWord> queue = new java.util.ArrayList<>(List.of(a, b));
        for (SavedWord w : List.copyOf(queue)) {
            w.schedule().applyAnswer(GOOD); // A: T7, B: T6
            queue.remove(w);
        }
        assertEquals(REVIEW, a.schedule().state());
        assertEquals(REVIEW, b.schedule().state());
        assertEquals(ra + 1, a.schedule().repetitions());
        assertEquals(rb + 1, b.schedule().repetitions());
        assertTrue(queue.isEmpty());
    }

    @Test @DisplayName("ТК-23 S4 Порожня черга: жодна картка не має строку, що настав")
    void tc23() {
        var a = word(1);
        dictionary.addWord(a);
        a.schedule().applyAnswer(AGAIN); // Чекає, строк через 10 хв
        var before = a.schedule().nextDue();
        assertFalse(dictionary.words().stream().anyMatch(w -> w.schedule().state() == WAITING && w.schedule().isOverdue()));
        assertEquals(WAITING, a.schedule().state());
        assertEquals(before, a.schedule().nextDue());
        assertEquals(1, a.schedule().repetitions());
    }

    @Test @DisplayName("ТК-24 S5 Користувач знає слово")
    void tc24() {
        var a = word(1);
        dictionary.addWord(a);
        var known = a.markKnown(); // T11
        assertEquals(Origin.MARKED, known.origin());
        assertEquals("word1", known.word());
        assertEquals(NEW, a.schedule().state());
        assertEquals(0, a.schedule().repetitions());
    }

    @Test @DisplayName("ТК-25 S6 Немає відповіді 30 хв: записів не створено")
    void tc25() {
        var a = word(1);
        dictionary.addWord(a);
        clock.advance(Duration.ofMinutes(30));
        assertEquals(1, dictionary.size());
        assertEquals(NEW, a.schedule().state());
        assertEquals(0, a.schedule().repetitions());
        assertTrue(a.known().isEmpty());
    }

    // ----- Приховані шляхи словника -----

    @Test @DisplayName("Прихований шлях: те саме слово вдруге відхиляється")
    void duplicate() {
        var a = word(1);
        dictionary.addWord(a);
        assertThrows(IllegalArgumentException.class, () -> dictionary.addWord(word(1)));
        assertEquals(1, dictionary.size());
    }

    @Test @DisplayName("Прихований шлях: вилучене слово не додається")
    void removedNotAdded() {
        var a = word(1);
        a.remove();
        assertThrows(IllegalArgumentException.class, () -> dictionary.addWord(a));
        assertEquals(0, dictionary.size());
    }

    @Test @DisplayName("Прихований шлях: видалити слово, якого немає")
    void removeUnknown() {
        assertThrows(IllegalArgumentException.class, () -> dictionary.removeWord(word(1)));
    }

    @Test @DisplayName("Видалення звільняє місце під ліміт, ВідомеСлово лишається")
    void removeFreesSlot() {
        fill(100);
        var first = dictionary.words().get(0);
        first.markKnown();
        dictionary.removeWord(first);
        assertEquals(99, dictionary.size());
        assertEquals(REMOVED, first.schedule().state());
        assertTrue(first.known().isPresent());
        dictionary.addWord(word(500));
        assertEquals(100, dictionary.size());
    }
}
