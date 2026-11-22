package ua.ztu.mapz.learning;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.Delta;
import ua.ztu.mapz.common.FrequencyCorpus;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «ОцінкаРівня» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class LevelAssessment {
    private final UUID id;
    private final LanguageCode language;
    private final int vocabularySize;
    private final String cefr;
    private final Instant completed;
    private final List<KnownWord> replenished = new ArrayList<>();

    public LevelAssessment(UUID id, LanguageCode language, int vocabularySize, String cefr, Instant completed) {
        this.id = Objects.requireNonNull(id);
        this.language = Objects.requireNonNull(language);
        this.vocabularySize = vocabularySize;
        this.cefr = Objects.requireNonNull(cefr);
        this.completed = Objects.requireNonNull(completed);
    }

    public LanguageCode language() { return language; }
    public int vocabularySize() { return vocabularySize; }
    public String cefr() { return cefr; }
    public void addReplenished(KnownWord item) { replenished.add(Objects.requireNonNull(item)); }

    /** Явна заглушка: формула похибки не задана моделлю. */
    public int error() {
        throw new StubNotImplementedException("Заглушка LevelAssessment.error: формула похибки не задана моделлю");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public List<String> derivedKnown(FrequencyCorpus corpus) {
        throw new StubNotImplementedException("Заглушка LevelAssessment.derivedKnown: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Delta dynamics() {
        throw new StubNotImplementedException("Заглушка LevelAssessment.dynamics: потребує сховища даних (поза межами фрагмента)");
    }
}
