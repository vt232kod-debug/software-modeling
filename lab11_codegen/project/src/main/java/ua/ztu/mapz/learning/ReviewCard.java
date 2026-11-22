package ua.ztu.mapz.learning;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Клас «СтанПовторення» з діаграми класів ЛР2; переходи T0-T12 за діаграмою станів ЛР5.
 * Час береться лише з {@link Clock}. Стан «Відкладена» та історія H (T13, T14) реалізовані лише в цьому навчальному коді.
 */
public class ReviewCard {
    private static final Duration AGAIN_STEP = Duration.ofMinutes(10);
    private static final Duration HARD_STEP = Duration.ofMinutes(15);

    private final UUID id;
    private final Clock clock;
    private Instant nextDue;
    private double stability;
    private double difficulty;
    private int repetitions;
    private int lapses;
    private Instant lastReview;
    private Duration remainingTime;
    private ReviewState state = ReviewState.NEW;
    /** Оцінка останньої відповіді: параметр події, потрібний для короткийКрок() без аргументів. */
    private Grade lastGrade;
    /** Псевдостан неглибокої історії H: підстан «Вчиться», з якого картку відкладено. */
    private ReviewState history;

    public ReviewCard(UUID id, Clock clock) {
        this.id = Objects.requireNonNull(id);
        this.clock = Objects.requireNonNull(clock);
        this.nextDue = clock.instant();
    }

    public UUID id() { return id; }
    public Instant nextDue() { return nextDue; }
    public double stability() { return stability; }
    public double difficulty() { return difficulty; }
    public int repetitions() { return repetitions; }
    public int lapses() { return lapses; }
    public java.util.Optional<Instant> lastReview() { return java.util.Optional.ofNullable(lastReview); }
    public java.util.Optional<Duration> remainingTime() { return java.util.Optional.ofNullable(remainingTime); }
    public ReviewState state() { return state; }

    /** прострочене() = наступне <= зараз. */
    public boolean isOverdue() {
        return !nextDue.isAfter(clock.instant());
    }

    /** наступнийІнтервал(): цілі дні, не менше одного. */
    public Duration nextInterval() {
        return Duration.ofDays(Math.max(1L, Math.round(stability)));
    }

    /** короткийКрок(): again дає 10 хв, hard дає 15 хв. */
    public Duration shortStep() {
        if (lastGrade == Grade.AGAIN) return AGAIN_STEP;
        if (lastGrade == Grade.HARD) return HARD_STEP;
        throw new IllegalStateException("Короткий крок задано лише для оцінок again і hard");
    }

    /** Подія коли(прострочене()): T3 Чекає -> Настав. */
    public void timeElapsed() {
        if (state == ReviewState.WAITING && isOverdue()) {
            state = ReviewState.DUE; // T3 Чекає -> Настав
            return;
        }
        if (state == ReviewState.WAITING) {
            throw new TransitionRejectedException("timeElapsed(): строк ще не настав, охоронна умова прострочене() хибна");
        }
        throw new TransitionRejectedException("timeElapsed() не має переходу зі стану " + state);
    }

    /** Подія застосуватиВідповідь(результат). */
    public void applyAnswer(ExerciseResult result) {
        applyAnswer(Objects.requireNonNull(result).grade());
    }

    public void applyAnswer(Grade grade) {
        Objects.requireNonNull(grade);
        boolean hardOrAgain = grade == Grade.AGAIN || grade == Grade.HARD;
        ReviewState target;
        switch (state) {
            case NEW -> target = hardOrAgain ? ReviewState.WAITING : ReviewState.REVIEW; // T1, T2
            case WAITING, DUE -> target = hardOrAgain ? ReviewState.WAITING : ReviewState.REVIEW; // T4, T5, T6
            case REVIEW -> target = grade == Grade.AGAIN ? ReviewState.RELEARNING : ReviewState.REVIEW; // T8, T7
            case RELEARNING -> target = hardOrAgain ? ReviewState.RELEARNING : ReviewState.REVIEW; // T9, T10
            default -> throw new TransitionRejectedException("applyAnswer() не має переходу зі стану " + state);
        }
        Instant now = clock.instant(); // один зріз часу на весь перехід
        lastGrade = grade;
        repetitions += 1;
        lastReview = now;
        state = target;
        if (target == ReviewState.REVIEW) {
            nextDue = now.plus(nextInterval()); // entry / наступне := зараз + наступнийІнтервал()
        } else {
            nextDue = now.plus(shortStep()); // Чекає і Перевчається: наступне := зараз + короткийКрок()
        }
        checkInvariants();
    }

    /**
     * Інваріанти картки (ЛР7: повторень ≥ 1 для слова в розписанні; діаграма ЛР5: наслідки переходів).
     * І1: повторень не від'ємне; у стані NEW повторень = 0 і відповіді ще не було.
     * І2: у розписанні (WAITING, DUE, REVIEW, RELEARNING) повторень ≥ 1, є остання оцінка й час останнього повторення.
     * І3: стани підстану «Вчиться» і RELEARNING досягнуті лише оцінками again або hard; REVIEW не після again.
     * І4: WAITING і DUE: наступне не раніше за останнє повторення + короткий крок (10 хв).
     * І5: REVIEW: наступне не раніше ніж за добу; RELEARNING: за короткий крок після останнього повторення.
     */
    private void checkInvariants() {
        boolean scheduled = state != ReviewState.NEW && state != ReviewState.REMOVED;
        check(repetitions >= 0, "І1: повторень не може бути від'ємним");
        check(state != ReviewState.NEW || (repetitions == 0 && lastReview == null && lastGrade == null),
                "І1: у стані NEW немає відповідей");
        check(!scheduled || (repetitions >= 1 && lastReview != null && lastGrade != null),
                "І2: у розписанні повторень >= 1, є остання оцінка і час");
        boolean shortGrade = lastGrade == Grade.AGAIN || lastGrade == Grade.HARD;
        check((state != ReviewState.WAITING && state != ReviewState.DUE && state != ReviewState.RELEARNING) || shortGrade,
                "І3: WAITING, DUE і RELEARNING лише після again або hard");
        check(state != ReviewState.REVIEW || lastGrade != Grade.AGAIN, "І3: REVIEW не настає після again");
        check((state != ReviewState.WAITING && state != ReviewState.DUE)
                        || !nextDue.isBefore(lastReview.plus(AGAIN_STEP)),
                "І4: наступне не раніше за останнє повторення + короткий крок");
        check(state != ReviewState.REVIEW || !nextDue.isBefore(lastReview.plus(Duration.ofDays(1))),
                "І5: у REVIEW наступне не раніше ніж за добу");
        check(state != ReviewState.RELEARNING || nextDue.equals(lastReview.plus(shortStep())),
                "І5: у RELEARNING наступне = останнє повторення + короткий крок");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException("Порушено інваріант " + message);
        }
    }

    /** T11 позначитиВідомим(): внутрішній перехід, стан і entry/exit не змінюються. */
    public void markKnown() {
        if (state == ReviewState.REMOVED) {
            throw new TransitionRejectedException("markKnown() не має переходу зі стану " + state);
        }
    }

    /** T12 видалити(): У словнику -> кінцевий стан. */
    public void remove() {
        if (state == ReviewState.REMOVED) {
            throw new TransitionRejectedException("remove() не має переходу зі стану " + state);
        }
        state = ReviewState.REMOVED;
    }

    /** T13 відкласти(): Вчиться -> Відкладена; запам'ятати підстан (H) і залишок строку. */
    public void postpone() {
        if (state != ReviewState.WAITING && state != ReviewState.DUE) {
            throw new TransitionRejectedException("postpone() не має переходу зі стану " + state);
        }
        Duration left = Duration.between(clock.instant(), nextDue);
        remainingTime = left.isNegative() ? Duration.ZERO : left;
        history = state;
        state = ReviewState.POSTPONED;
    }

    /** T14 продовжити(): Відкладена -> H; відновити підстан і залишок строку. */
    public void resume() {
        if (state != ReviewState.POSTPONED) {
            throw new TransitionRejectedException("resume() не має переходу зі стану " + state);
        }
        state = history;
        nextDue = clock.instant().plus(remainingTime);
        history = null;
        remainingTime = null;
        checkInvariants();
    }
}
