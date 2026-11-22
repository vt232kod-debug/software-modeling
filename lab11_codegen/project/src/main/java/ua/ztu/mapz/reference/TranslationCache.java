package ua.ztu.mapz.reference;

import java.util.List;
import java.util.Objects;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.Sha256;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «КешПерекладу» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class TranslationCache {
    private final Sha256 key;
    private final LanguageCode sourceLanguage;
    private final LanguageCode targetLanguage;
    private final List<String> translations;
    private final String provider;

    public TranslationCache(Sha256 key, LanguageCode sourceLanguage, LanguageCode targetLanguage, List<String> translations, String provider) {
        this.key = Objects.requireNonNull(key);
        this.sourceLanguage = Objects.requireNonNull(sourceLanguage);
        this.targetLanguage = Objects.requireNonNull(targetLanguage);
        this.translations = List.copyOf(translations);
        this.provider = Objects.requireNonNull(provider);
    }

    public LanguageCode sourceLanguage() { return sourceLanguage; }
    public LanguageCode targetLanguage() { return targetLanguage; }
    public List<String> translations() { return List.copyOf(translations); }
    public String provider() { return provider; }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public List<String> find(Sha256 key) {
        throw new StubNotImplementedException("Заглушка TranslationCache.find: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public void save(Sha256 key, List<String> translations) {
        throw new StubNotImplementedException("Заглушка TranslationCache.save: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: поведінку не задано моделями. */
    public boolean isPartial() {
        throw new StubNotImplementedException("Заглушка TranslationCache.isPartial: поведінку не задано моделями");
    }

    public int lineCount() { return translations.size(); }
}
