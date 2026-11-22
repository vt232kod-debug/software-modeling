package ua.ztu.mapz.common;

import java.util.Objects;

/** Тип «Email» з діаграми класів ЛР2: обгортка над рядком з перевіркою. */
public record Email(String address) {
    public Email {
        Objects.requireNonNull(address); if (!address.contains("@")) throw new IllegalArgumentException("Пошта має містити @");
    }
}
