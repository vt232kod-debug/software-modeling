package ua.ztu.mapz.common;

import java.util.Objects;

/** Тип «JSON» з діаграми класів ЛР2: обгортка над рядком з перевіркою. */
public record Json(String text) {
    public Json {
        Objects.requireNonNull(text);
    }
}
