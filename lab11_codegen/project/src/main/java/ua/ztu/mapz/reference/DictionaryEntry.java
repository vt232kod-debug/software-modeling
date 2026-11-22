package ua.ztu.mapz.reference;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.Meaning;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «СловниковаСтаття» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class DictionaryEntry {
    private final UUID id;
    private final String lemma;
    private final String languagePair;
    private final double importance;
    private final List<Meaning> meanings;

    public DictionaryEntry(UUID id, String lemma, String languagePair, double importance, List<Meaning> meanings) {
        this.id = Objects.requireNonNull(id);
        this.lemma = Objects.requireNonNull(lemma);
        this.languagePair = Objects.requireNonNull(languagePair);
        this.importance = importance;
        this.meanings = List.copyOf(meanings);
    }

    public String lemma() { return lemma; }
    public String languagePair() { return languagePair; }
    public double importance() { return importance; }
    public List<Meaning> meanings() { return List.copyOf(meanings); }

    /** Явна заглушка: склад значень не заданий моделлю. */
    public List<String> mainTranslations(int n) {
        throw new StubNotImplementedException("Заглушка DictionaryEntry.mainTranslations: склад значень не заданий моделлю");
    }

    /** Явна заглушка: морфологія не задана моделлю. */
    public boolean forAnyForm(String form) {
        throw new StubNotImplementedException("Заглушка DictionaryEntry.forAnyForm: морфологія не задана моделлю");
    }
}
