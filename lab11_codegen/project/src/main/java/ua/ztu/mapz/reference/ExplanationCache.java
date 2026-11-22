package ua.ztu.mapz.reference;

import java.time.Instant;
import java.util.Objects;
import ua.ztu.mapz.common.ExplanationKind;
import ua.ztu.mapz.common.Json;
import ua.ztu.mapz.common.Sha256;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «КешПояснень» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class ExplanationCache {
    private final Sha256 key;
    private final ExplanationKind kind;
    private final String query;
    private final Json response;
    private final String provider;
    private final Instant lastUsed;

    public ExplanationCache(Sha256 key, ExplanationKind kind, String query, Json response, String provider, Instant lastUsed) {
        this.key = Objects.requireNonNull(key);
        this.kind = Objects.requireNonNull(kind);
        this.query = Objects.requireNonNull(query);
        this.response = Objects.requireNonNull(response);
        this.provider = Objects.requireNonNull(provider);
        this.lastUsed = Objects.requireNonNull(lastUsed);
    }

    public ExplanationKind kind() { return kind; }
    public String query() { return query; }
    public Json response() { return response; }
    public String provider() { return provider; }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Json find(Sha256 key) {
        throw new StubNotImplementedException("Заглушка ExplanationCache.find: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public void save(Sha256 key, Json response) {
        throw new StubNotImplementedException("Заглушка ExplanationCache.save: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: строк придатності не заданий моделлю. */
    public boolean isStale() {
        throw new StubNotImplementedException("Заглушка ExplanationCache.isStale: строк придатності не заданий моделлю");
    }
}
