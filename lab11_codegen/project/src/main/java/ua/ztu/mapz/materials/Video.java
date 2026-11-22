package ua.ztu.mapz.materials;

import java.net.URI;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.Platform;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.Utterance;
import ua.ztu.mapz.reference.RecognitionJob;
import ua.ztu.mapz.reference.Transcript;

/**
 * Клас «Відео» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class Video extends Material {
    private final Platform platform;
    private final String externalId;
    private final long durationMs;
    private long lastPositionMs;
    private Transcript transcript;
    private RecognitionJob recognitionJob;

    public Video(UUID id, String title, LanguageCode contentLanguage, Platform platform, String externalId, long durationMs) {
        super(id, title, contentLanguage);
        this.platform = Objects.requireNonNull(platform);
        this.externalId = Objects.requireNonNull(externalId);
        this.durationMs = durationMs;
    }

    public Platform platform() { return platform; }
    public String externalId() { return externalId; }
    public long durationMs() { return durationMs; }
    public long lastPositionMs() { return lastPositionMs; }
    public Optional<Transcript> transcript() { return Optional.ofNullable(transcript); }
    public void setTranscript(Transcript transcript) { this.transcript = transcript; }
    public Optional<RecognitionJob> recognitionJob() { return Optional.ofNullable(recognitionJob); }
    public void setRecognitionJob(RecognitionJob recognitionJob) { this.recognitionJob = recognitionJob; }
    public void setLastPositionMs(long lastPositionMs) { this.lastPositionMs = lastPositionMs; }

    /** Явна заглушка: потребує мережі або зовнішнього сервісу. */
    @Override
    public Iterable<Utterance> textSource() {
        throw new StubNotImplementedException("Заглушка Video.textSource: потребує мережі або зовнішнього сервісу");
    }

    /** Явна заглушка: схема посилань платформи не задана моделлю. */
    public URI linkToMoment(long ms) {
        throw new StubNotImplementedException("Заглушка Video.linkToMoment: схема посилань платформи не задана моделлю");
    }
}
