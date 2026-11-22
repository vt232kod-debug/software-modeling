package ua.ztu.mapz.materials;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.Progress;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.Utterance;
import ua.ztu.mapz.learning.KnownWord;

/**
 * Клас «Матеріал» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public abstract class Material {
    protected final UUID id;
    private final String title;
    private final LanguageCode contentLanguage;
    private double clarity;
    private final Map<String,Integer> frequencyMap = new HashMap<>();
    private int tokenCount;

    protected Material(UUID id, String title, LanguageCode contentLanguage) {
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.contentLanguage = Objects.requireNonNull(contentLanguage);
    }

    public UUID id() { return id; }
    public String title() { return title; }
    public LanguageCode contentLanguage() { return contentLanguage; }
    public double clarity() { return clarity; }
    public void setClarity(double clarity) { this.clarity = clarity; }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public double recalcClarity(Set<KnownWord> profile) {
        throw new StubNotImplementedException("Заглушка Material.recalcClarity: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Progress readingPosition() {
        throw new StubNotImplementedException("Заглушка Material.readingPosition: потребує сховища даних (поза межами фрагмента)");
    }

    public abstract Iterable<Utterance> textSource();
}
