package ua.ztu.mapz.account;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.SubscriptionStatus;
import ua.ztu.mapz.common.UsageKind;

/**
 * Клас «Підписка» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class Subscription {
    private final UUID id;
    private final String provider;
    private final String externalId;
    private SubscriptionStatus status;
    private final Instant periodEnd;

    public Subscription(UUID id, String provider, String externalId, SubscriptionStatus status, Instant periodEnd) {
        this.id = Objects.requireNonNull(id);
        this.provider = Objects.requireNonNull(provider);
        this.externalId = Objects.requireNonNull(externalId);
        this.status = Objects.requireNonNull(status);
        this.periodEnd = Objects.requireNonNull(periodEnd);
    }

    public String provider() { return provider; }
    public String externalId() { return externalId; }
    public SubscriptionStatus status() { return status; }
    public Instant periodEnd() { return periodEnd; }

    /** Явна заглушка: статуси підписки в моделі не перелічено. */
    public boolean isActive() {
        throw new StubNotImplementedException("Заглушка Subscription.isActive: статуси підписки в моделі не перелічено");
    }

    /** Явна заглушка: статуси підписки в моделі не перелічено. */
    public boolean isTrial() {
        throw new StubNotImplementedException("Заглушка Subscription.isTrial: статуси підписки в моделі не перелічено");
    }

    /** Явна заглушка: ліміти тарифів належать модулю 5. */
    public int ceiling(UsageKind kind) {
        throw new StubNotImplementedException("Заглушка Subscription.ceiling: ліміти тарифів належать модулю 5");
    }
}
