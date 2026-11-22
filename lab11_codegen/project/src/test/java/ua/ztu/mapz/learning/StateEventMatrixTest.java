package ua.ztu.mapz.learning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Duration;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ua.ztu.mapz.common.LanguageCode;

/** Таблиця «стан × подія» діаграми ЛР5: 7 станів, 6 подій, 21 перехід і 21 прихований шлях. */
class StateEventMatrixTest {
    enum Event { ANSWER, TIME, POSTPONE, RESUME, MARK_KNOWN, REMOVE }

    private static EnumSet<ReviewState> allowed(Event event) {
        return switch (event) {
            case ANSWER -> EnumSet.of(ReviewState.NEW, ReviewState.WAITING, ReviewState.DUE, ReviewState.REVIEW, ReviewState.RELEARNING);
            case TIME -> EnumSet.of(ReviewState.WAITING); // T3
            case POSTPONE -> EnumSet.of(ReviewState.WAITING, ReviewState.DUE); // T13
            case RESUME -> EnumSet.of(ReviewState.POSTPONED); // T14
            case MARK_KNOWN, REMOVE -> EnumSet.complementOf(EnumSet.of(ReviewState.REMOVED)); // T11, T12
        };
    }

    private static Stream<Arguments> cells(boolean transition) {
        return Arrays.stream(ReviewState.values()).flatMap(state -> Arrays.stream(Event.values())
                .filter(event -> allowed(event).contains(state) == transition)
                .map(event -> Arguments.of(state, event)));
    }

    static Stream<Arguments> sneakPaths() { return cells(false); }

    static Stream<Arguments> transitions() { return cells(true); }

    private final MutableClock clock = new MutableClock();

    private ReviewCard cardIn(ReviewState state) {
        var card = SavedWord.create("apple", "яблуко", "an apple", new LanguageCode("en"), new LanguageCode("uk"), clock).schedule();
        switch (state) {
            case NEW -> { }
            case WAITING -> card.applyAnswer(Grade.AGAIN);
            case DUE -> { card.applyAnswer(Grade.AGAIN); clock.advance(Duration.ofMinutes(10)); card.timeElapsed(); }
            case REVIEW -> card.applyAnswer(Grade.GOOD);
            case RELEARNING -> { card.applyAnswer(Grade.GOOD); card.applyAnswer(Grade.AGAIN); }
            case POSTPONED -> { card.applyAnswer(Grade.AGAIN); card.postpone(); }
            case REMOVED -> card.remove();
        }
        assertEquals(state, card.state());
        return card;
    }

    private void fire(ReviewCard card, Event event) {
        switch (event) {
            case ANSWER -> card.applyAnswer(Grade.GOOD);
            case TIME -> { clock.advance(Duration.ofMinutes(20)); card.timeElapsed(); }
            case POSTPONE -> card.postpone();
            case RESUME -> card.resume();
            case MARK_KNOWN -> card.markKnown();
            case REMOVE -> card.remove();
        }
    }

    @ParameterizedTest(name = "{0} + {1}: відхилено")
    @MethodSource("sneakPaths")
    @DisplayName("Усі приховані шляхи: подія відхилена, картка не змінена")
    void sneakPathIsRejected(ReviewState state, Event event) {
        var card = cardIn(state);
        var due = card.nextDue();
        int repetitions = card.repetitions();
        assertThrows(TransitionRejectedException.class, () -> fire(card, event));
        assertEquals(state, card.state());
        assertEquals(repetitions, card.repetitions());
        assertEquals(due, card.nextDue());
    }

    @ParameterizedTest(name = "{0} + {1}: перехід")
    @MethodSource("transitions")
    @DisplayName("Усі переходи таблиці: подія прийнята, стан за діаграмою")
    void transitionIsAccepted(ReviewState state, Event event) {
        var card = cardIn(state);
        fire(card, event);
        ReviewState expected = switch (event) {
            case ANSWER -> ReviewState.REVIEW; // оцінка good
            case TIME -> ReviewState.DUE;
            case POSTPONE -> ReviewState.POSTPONED;
            case RESUME -> ReviewState.WAITING; // H пам'ятає «Чекає»
            case MARK_KNOWN -> state; // внутрішній перехід
            case REMOVE -> ReviewState.REMOVED;
        };
        assertEquals(expected, card.state());
    }
}
