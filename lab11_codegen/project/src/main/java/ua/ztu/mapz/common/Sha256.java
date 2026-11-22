package ua.ztu.mapz.common;

import java.util.Objects;

/** Тип «SHA256» з діаграми класів ЛР2: обгортка над рядком з перевіркою. */
public record Sha256(String hex) {
    public Sha256 {
        Objects.requireNonNull(hex); if (!hex.matches("[0-9a-f]{64}")) throw new IllegalArgumentException("SHA-256 має бути 64 шістнадцятковими цифрами");
    }
}
