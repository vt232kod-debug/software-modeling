package ua.ztu.mapz.account;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Objects;
import ua.ztu.mapz.common.Plan;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.UsageKind;

/**
 * Клас «ЛічильникВикористання» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class UsageCounter {
    private final LocalDate day;
    private final UsageKind kind;
    private int count;

    public UsageCounter(LocalDate day, UsageKind kind, int count) {
        this.day = Objects.requireNonNull(day);
        this.kind = Objects.requireNonNull(kind);
        this.count = count;
    }

    public LocalDate day() { return day; }
    public UsageKind kind() { return kind; }
    public int count() { return count; }

    public void charge(int n) { if (n < 0) throw new IllegalArgumentException("Списання не може бути від'ємним"); count += n; }

    /** Явна заглушка: ліміти тарифів належать модулю 5. */
    public int remaining(Plan plan) {
        throw new StubNotImplementedException("Заглушка UsageCounter.remaining: ліміти тарифів належать модулю 5");
    }

    /** Явна заглушка: потребує Clock і часового поясу, не заданих моделлю. */
    public Duration resetIn() {
        throw new StubNotImplementedException("Заглушка UsageCounter.resetIn: потребує Clock і часового поясу, не заданих моделлю");
    }
}
