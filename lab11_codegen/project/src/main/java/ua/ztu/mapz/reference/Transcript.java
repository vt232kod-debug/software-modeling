package ua.ztu.mapz.reference;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.Platform;
import ua.ztu.mapz.common.Sha256;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.Utterance;

/**
 * Клас «Транскрипт» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class Transcript {
    private final UUID id;
    private final Platform platform;
    private final String videoId;
    private final LanguageCode language;
    private final List<Utterance> utterances;
    private final String provider;
    private final List<TranslationCache> translations = new ArrayList<>();
    private TrackRetelling retelling;

    public Transcript(UUID id, Platform platform, String videoId, LanguageCode language, List<Utterance> utterances, String provider) {
        this.id = Objects.requireNonNull(id);
        this.platform = Objects.requireNonNull(platform);
        this.videoId = Objects.requireNonNull(videoId);
        this.language = Objects.requireNonNull(language);
        this.utterances = List.copyOf(utterances);
        this.provider = Objects.requireNonNull(provider);
    }

    public Platform platform() { return platform; }
    public String videoId() { return videoId; }
    public LanguageCode language() { return language; }
    public List<Utterance> utterances() { return List.copyOf(utterances); }
    public String provider() { return provider; }
    public void addTranslation(TranslationCache item) { translations.add(Objects.requireNonNull(item)); }
    public Optional<TrackRetelling> retelling() { return Optional.ofNullable(retelling); }
    public void setRetelling(TrackRetelling retelling) { this.retelling = retelling; }

    /** Явна заглушка: склад реплік у моделі не заданий. */
    public Utterance utteranceAt(long ms) {
        throw new StubNotImplementedException("Заглушка Transcript.utteranceAt: склад реплік у моделі не заданий");
    }

    /** Явна заглушка: алгоритм відбитка не заданий моделлю. */
    public Sha256 fingerprint() {
        throw new StubNotImplementedException("Заглушка Transcript.fingerprint: алгоритм відбитка не заданий моделлю");
    }

    /** Явна заглушка: потребує мережі або зовнішнього сервісу. */
    public Transcript translate(LanguageCode target) {
        throw new StubNotImplementedException("Заглушка Transcript.translate: потребує мережі або зовнішнього сервісу");
    }

    public int utteranceCount() { return utterances.size(); }
}
