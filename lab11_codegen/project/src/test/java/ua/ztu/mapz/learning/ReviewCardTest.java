package ua.ztu.mapz.learning;

import static org.junit.jupiter.api.Assertions.*;
import static ua.ztu.mapz.learning.Grade.*;
import static ua.ztu.mapz.learning.ReviewState.*;

import java.time.Duration;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.ztu.mapz.common.LanguageCode;

/** Тест-кейси TC01-TC19 з models/Лаб10_тест_кейси.csv і приховані шляхи діаграми станів ЛР5. */
class ReviewCardTest {
    private MutableClock clock;
    private SavedWord word;
    private ReviewCard card;

    @BeforeEach
    void setUp() {
        clock = new MutableClock();
        word = SavedWord.create("apple", "яблуко", "an apple", new LanguageCode("en"), new LanguageCode("uk"), clock);
        card = word.schedule();
    }

    private void toWaiting() { card.applyAnswer(AGAIN); }
    private void toDue() { toWaiting(); clock.advance(Duration.ofMinutes(10)); card.timeElapsed(); }
    private void toReview() { card.applyAnswer(GOOD); }
    private void toRelearning() { card.applyAnswer(GOOD); card.applyAnswer(AGAIN); }
    private void toRemoved() { card.remove(); }

    private void assertRejected(Runnable event, ReviewState expected, int repetitions) {
        var before = card.nextDue();
        assertThrows(TransitionRejectedException.class, event::run);
        assertEquals(expected, card.state());
        assertEquals(repetitions, card.repetitions());
        assertEquals(before, card.nextDue());
    }

    @Test @DisplayName("ТК-01 Перша помилка нової картки")
    void tc01() {
        assertEquals(NEW, card.state()); // T0
        card.applyAnswer(AGAIN); // T1
        assertEquals(WAITING, card.state());
        assertEquals(1, card.repetitions());
        assertEquals(clock.instant().plus(Duration.ofMinutes(10)), card.nextDue());
    }

    @Test @DisplayName("ТК-02 Перша добра відповідь")
    void tc02() {
        card.applyAnswer(GOOD); // T2
        assertEquals(REVIEW, card.state());
        assertEquals(1, card.repetitions());
        assertEquals(clock.instant().plus(card.nextInterval()), card.nextDue()); // entry Повторення
    }

    @Test @DisplayName("ТК-03 Hard, настання строку, easy")
    void tc03() {
        card.applyAnswer(HARD); // T1
        assertEquals(WAITING, card.state());
        assertEquals(clock.instant().plus(Duration.ofMinutes(15)), card.nextDue());
        clock.advance(Duration.ofMinutes(15));
        card.timeElapsed(); // T3
        assertEquals(DUE, card.state());
        card.applyAnswer(EASY); // T6
        assertEquals(REVIEW, card.state());
        assertEquals(2, card.repetitions());
    }

    @Test @DisplayName("ТК-04 Цикл у Вчиться: помилки між строками")
    void tc04() {
        card.applyAnswer(AGAIN); // T1
        card.applyAnswer(HARD); // T5
        assertEquals(WAITING, card.state());
        clock.advance(Duration.ofMinutes(15));
        card.timeElapsed(); // T3
        assertEquals(DUE, card.state());
        card.applyAnswer(HARD); // T4
        assertEquals(WAITING, card.state());
        clock.advance(Duration.ofMinutes(15));
        card.timeElapsed(); // T3
        card.applyAnswer(GOOD); // T6
        assertEquals(REVIEW, card.state());
        assertEquals(4, card.repetitions());
    }

    @Test @DisplayName("ТК-05 Відповіді hard, good, easy у Повторення")
    void tc05() {
        card.applyAnswer(GOOD); // T2
        card.applyAnswer(HARD); // T7
        card.applyAnswer(EASY); // T7
        card.applyAnswer(GOOD); // T7
        assertEquals(REVIEW, card.state());
        assertEquals(4, card.repetitions());
    }

    @Test @DisplayName("ТК-06 Забування й відновлення")
    void tc06() {
        card.applyAnswer(EASY); // T2
        card.applyAnswer(AGAIN); // T8
        assertEquals(RELEARNING, card.state());
        assertEquals(clock.instant().plus(Duration.ofMinutes(10)), card.nextDue()); // entry Перевчається
        card.applyAnswer(HARD); // T9
        card.applyAnswer(AGAIN); // T9
        assertEquals(RELEARNING, card.state());
        card.applyAnswer(GOOD); // T10
        assertEquals(REVIEW, card.state());
        assertEquals(5, card.repetitions());
        assertEquals(clock.instant().plus(Duration.ofDays(1)), card.nextDue()); // entry Повторення
    }

    @Test @DisplayName("ТК-07 Вихід із Перевчається через easy")
    void tc07() {
        card.applyAnswer(GOOD);
        card.applyAnswer(AGAIN); // T8
        card.applyAnswer(EASY); // T10
        assertEquals(REVIEW, card.state());
        assertEquals(3, card.repetitions());
    }

    @Test @DisplayName("ТК-08 Внутрішній перехід позначитиВідомим")
    void tc08() {
        card.applyAnswer(GOOD);
        var due = card.nextDue();
        var last = card.lastReview();
        KnownWord known = word.markKnown(); // T11
        assertEquals(REVIEW, card.state());
        assertEquals(1, card.repetitions());
        assertEquals(due, card.nextDue()); // entry/exit не виконувались
        assertEquals(last, card.lastReview());
        assertSame(known, word.known().orElseThrow());
        assertEquals(Origin.MARKED, known.origin());
    }

    @Test @DisplayName("ТК-09 Видалення зі стану Чекає")
    void tc09() {
        card.applyAnswer(AGAIN);
        card.remove(); // T12
        assertEquals(REMOVED, card.state());
    }

    @Test @DisplayName("ТК-10 Видалення після позначки відомим")
    void tc10() {
        card.applyAnswer(GOOD);
        word.markKnown(); // T11
        word.remove(); // T12
        assertEquals(REMOVED, card.state());
        assertTrue(word.known().isPresent()); // ВідомеСлово залишилось
    }

    @Test @DisplayName("ТК-11 Межа: наступне = зараз")
    void tc11() {
        toWaiting();
        clock.advance(Duration.ofMinutes(10)); // наступне - зараз = 0 с
        assertTrue(card.isOverdue());
        card.timeElapsed(); // T3
        assertEquals(DUE, card.state());
    }

    @Test @DisplayName("ТК-12 Межа: наступне = зараз + 1 с")
    void tc12() {
        toWaiting();
        clock.advance(Duration.ofMinutes(10).minusSeconds(1));
        assertFalse(card.isOverdue());
        assertRejected(card::timeElapsed, WAITING, 1);
    }

    @Test @DisplayName("ТК-13 Межа: наступне = зараз - 1 с")
    void tc13() {
        toWaiting();
        clock.advance(Duration.ofMinutes(10).plusSeconds(1));
        assertTrue(card.isOverdue());
        card.timeElapsed(); // T3
        assertEquals(DUE, card.state());
    }

    @Test @DisplayName("ТК-14 Нова: час не діє")
    void tc14() {
        assertRejected(card::timeElapsed, NEW, 0);
    }

    @Test @DisplayName("ТК-15 Настав: повторна подія часу")
    void tc15() {
        toDue();
        assertRejected(card::timeElapsed, DUE, 1);
    }

    @Test @DisplayName("ТК-16 Повторення: час не діє")
    void tc16() {
        toReview();
        assertRejected(card::timeElapsed, REVIEW, 1);
    }

    @Test @DisplayName("ТК-17 Перевчається: час не діє")
    void tc17() {
        toRelearning();
        assertRejected(card::timeElapsed, RELEARNING, 2);
    }

    @Test @DisplayName("ТК-18 Вилучена: відповідь")
    void tc18() {
        toRemoved();
        assertRejected(() -> card.applyAnswer(GOOD), REMOVED, 0);
    }

    @Test @DisplayName("ТК-19 Вилучена: позначитиВідомим")
    void tc19() {
        toRemoved();
        assertThrows(TransitionRejectedException.class, word::markKnown);
        assertEquals(REMOVED, card.state());
        assertTrue(word.known().isEmpty());
    }

    // ----- Додаткові приховані шляхи, яких немає в CSV -----

    @Test @DisplayName("Прихований шлях: Вилучена, видалити повторно")
    void removedRemove() {
        toRemoved();
        assertRejected(card::remove, REMOVED, 0);
    }

    @Test @DisplayName("Прихований шлях: Вилучена, час")
    void removedTime() {
        toRemoved();
        assertRejected(card::timeElapsed, REMOVED, 0);
    }

    @Test @DisplayName("Прихований шлях: повторне позначитиВідомим відхиляється, ВідомеСлово одне")
    void markKnownTwice() {
        card.applyAnswer(GOOD);
        var first = word.markKnown();
        assertThrows(TransitionRejectedException.class, word::markKnown);
        assertSame(first, word.known().orElseThrow());
        assertEquals(REVIEW, card.state());
    }

    @Test @DisplayName("Прихований шлях: позначитиВідомим у стані Нова (внутрішній перехід у словнику)")
    void markKnownInNew() {
        word.markKnown();
        assertEquals(NEW, card.state());
        assertEquals(0, card.repetitions());
    }

    @Test @DisplayName("Прихований шлях: відповідь у стані Настав з again дає T4")
    void dueAgain() {
        toDue();
        card.applyAnswer(AGAIN); // T4
        assertEquals(WAITING, card.state());
        assertEquals(clock.instant().plus(Duration.ofMinutes(10)), card.nextDue());
    }

    @Test @DisplayName("Прихований шлях: відповідь у стані Чекає з good дає T6")
    void waitingGood() {
        toWaiting();
        card.applyAnswer(GOOD); // T6 з Вчиться
        assertEquals(REVIEW, card.state());
    }

    @Test @DisplayName("Прихований шлях: відповідь типу ExerciseResult і null")
    void exerciseResultAndNull() {
        card.applyAnswer(new ExerciseResult(GOOD));
        assertEquals(REVIEW, card.state());
        assertThrows(NullPointerException.class, () -> card.applyAnswer((Grade) null));
        assertEquals(1, card.repetitions());
    }

    @Test @DisplayName("Прихований шлях: короткийКрок без again/hard і наступнийІнтервал не менше доби")
    void stepsAndInterval() {
        assertThrows(IllegalStateException.class, card::shortStep);
        assertEquals(Duration.ofDays(1), card.nextInterval());
    }

    @Test @DisplayName("T13, T14: історія H повертає у Чекає із залишком строку")
    void historyRestoresWaiting() {
        toWaiting();
        clock.advance(Duration.ofMinutes(4));
        card.postpone(); // T13
        assertEquals(POSTPONED, card.state());
        assertEquals(Duration.ofMinutes(6), card.remainingTime().orElseThrow());
        clock.advance(Duration.ofHours(3));
        card.resume(); // T14
        assertEquals(WAITING, card.state());
        assertEquals(clock.instant().plus(Duration.ofMinutes(6)), card.nextDue());
        assertTrue(card.remainingTime().isEmpty());
    }

    @Test @DisplayName("T13, T14: історія H повертає у Настав")
    void historyRestoresDue() {
        toDue();
        card.postpone(); // T13
        card.resume(); // T14
        assertEquals(DUE, card.state());
        assertTrue(card.isOverdue());
    }

    @Test @DisplayName("Ідентифікатор слова детермінований")
    void deterministicId() {
        var other = SavedWord.create("apple", "яблуко", "an apple", new LanguageCode("en"), new LanguageCode("uk"), clock);
        assertEquals(word.id(), other.id());
        assertNotEquals(new UUID(0, 0), word.id());
    }
}
