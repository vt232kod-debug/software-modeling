package ua.ztu.mapz.account;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.Json;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «НалаштуванняКористувача» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class UserSetting {
    private final UUID id;
    private final String key;
    private final Json value;
    private final Instant updated;

    public UserSetting(UUID id, String key, Json value, Instant updated) {
        this.id = Objects.requireNonNull(id);
        this.key = Objects.requireNonNull(key);
        this.value = Objects.requireNonNull(value);
        this.updated = Objects.requireNonNull(updated);
    }

    public String key() { return key; }
    public Json value() { return value; }

    /** Явна заглушка: поведінку не задано моделями. */
    public void set(String key, Json value) {
        throw new StubNotImplementedException("Заглушка UserSetting.set: поведінку не задано моделями");
    }

    /** Явна заглушка: поведінку не задано моделями. */
    public boolean isSecret() {
        throw new StubNotImplementedException("Заглушка UserSetting.isSecret: поведінку не задано моделями");
    }
}
