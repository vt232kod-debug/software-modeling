package ua.ztu.mapz.sources;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import ua.ztu.mapz.common.Platform;

/**
 * Клас «ФабрикаДжерелСубтитрів» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class SubtitleSourceFactory {
    private final Map<Platform,Supplier<? extends SubtitleSource>> registry = new HashMap<>();
    private Platform defaultPlatform;
    private SubtitleSource active;

    public SubtitleSource create(Platform platform) { Supplier<? extends SubtitleSource> s = registry.get(Objects.requireNonNull(platform)); if (s == null) throw new IllegalArgumentException("Платформу не зареєстровано: " + platform); return s.get(); }

    public void register(Platform platform, Supplier<? extends SubtitleSource> factory) { registry.put(Objects.requireNonNull(platform), Objects.requireNonNull(factory)); }
}
