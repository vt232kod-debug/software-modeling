package ua.ztu.mapz.learning;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «ТемаСловника» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class VocabularyTopic {
    private final UUID id;
    private String name;
    private final String icon;
    private final boolean service;
    private final Instant opened;

    public VocabularyTopic(UUID id, String name, String icon, boolean service, Instant opened) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.icon = Objects.requireNonNull(icon);
        this.service = service;
        this.opened = Objects.requireNonNull(opened);
    }

    public String name() { return name; }
    public String icon() { return icon; }
    public boolean isService() { return service; }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public double progress() {
        throw new StubNotImplementedException("Заглушка VocabularyTopic.progress: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public int newCount() {
        throw new StubNotImplementedException("Заглушка VocabularyTopic.newCount: потребує сховища даних (поза межами фрагмента)");
    }

    public void rename(String name) { Objects.requireNonNull(name); if (name.isBlank()) throw new IllegalArgumentException("Назва теми не може бути порожньою"); this.name = name; }
}
