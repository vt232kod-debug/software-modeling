package ua.ztu.mapz.reference;

import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.JobState;
import ua.ztu.mapz.common.Platform;
import ua.ztu.mapz.common.StubNotImplementedException;

/**
 * Клас «РоботаРозпізнавання» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class RecognitionJob {
    private final UUID id;
    private final Platform platform;
    private final String videoId;
    private JobState state;
    private String stage;
    private int attempts;
    private long audioDurationMs;

    public RecognitionJob(UUID id, Platform platform, String videoId, JobState state) {
        this.id = Objects.requireNonNull(id);
        this.platform = Objects.requireNonNull(platform);
        this.videoId = Objects.requireNonNull(videoId);
        this.state = Objects.requireNonNull(state);
    }

    public Platform platform() { return platform; }
    public String videoId() { return videoId; }
    public JobState state() { return state; }
    public int attempts() { return attempts; }
    public long audioDurationMs() { return audioDurationMs; }
    public void setAttempts(int attempts) { this.attempts = attempts; }
    public void setAudioDurationMs(long audioDurationMs) { this.audioDurationMs = audioDurationMs; }

    /** Явна заглушка: стани роботи в моделі не перелічено. */
    public void advance(JobState state) {
        throw new StubNotImplementedException("Заглушка RecognitionJob.advance: стани роботи в моделі не перелічено");
    }

    /** Явна заглушка: стани роботи в моделі не перелічено. */
    public boolean isDone() {
        throw new StubNotImplementedException("Заглушка RecognitionJob.isDone: стани роботи в моделі не перелічено");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public String failureReason() {
        throw new StubNotImplementedException("Заглушка RecognitionJob.failureReason: потребує сховища даних (поза межами фрагмента)");
    }
}
