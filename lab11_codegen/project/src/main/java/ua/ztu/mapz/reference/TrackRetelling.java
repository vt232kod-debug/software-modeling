package ua.ztu.mapz.reference;

import java.util.List;
import java.util.Objects;
import ua.ztu.mapz.common.Json;
import ua.ztu.mapz.common.Sha256;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «ПереказДоріжки» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class TrackRetelling {
    private final Sha256 key;
    private final String title;
    private final Json retelling;

    public TrackRetelling(Sha256 key, String title, Json retelling) {
        this.key = Objects.requireNonNull(key);
        this.title = Objects.requireNonNull(title);
        this.retelling = Objects.requireNonNull(retelling);
    }

    public String title() { return title; }
    public Json retelling() { return retelling; }

    /** Явна заглушка: поведінку не задано моделями. */
    public List<String> lines() {
        throw new StubNotImplementedException("Заглушка TrackRetelling.lines: поведінку не задано моделями");
    }

    /** Явна заглушка: поведінку не задано моделями. */
    public boolean matches(Transcript t) {
        throw new StubNotImplementedException("Заглушка TrackRetelling.matches: поведінку не задано моделями");
    }

    /** Явна заглушка: число рядків випливає з JSON, склад якого не заданий. */
    public int lineCount() {
        throw new StubNotImplementedException("Заглушка TrackRetelling.lineCount: число рядків випливає з JSON, склад якого не заданий");
    }
}
