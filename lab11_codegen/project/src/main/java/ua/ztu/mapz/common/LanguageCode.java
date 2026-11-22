package ua.ztu.mapz.common;

import java.util.Objects;

/** Тип «КодМови» з діаграми класів ЛР2: обгортка над рядком з перевіркою. */
public record LanguageCode(String code) {
    public LanguageCode {
        Objects.requireNonNull(code); if (code.isBlank()) throw new IllegalArgumentException("Код мови не може бути порожнім");
    }
}
