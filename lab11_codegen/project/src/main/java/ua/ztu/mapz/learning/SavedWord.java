package ua.ztu.mapz.learning;

import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import ua.ztu.mapz.common.Accent;
import ua.ztu.mapz.common.Audio;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.materials.Material;
import ua.ztu.mapz.reference.DictionaryEntry;
import ua.ztu.mapz.reference.ExplanationCache;

/** Клас «ЗбереженеСлово» з діаграми класів ЛР2. Розписання (ReviewCard) створюється разом зі словом у стані NEW. */
public class SavedWord {
    private final UUID id;
    private final String word;
    private final String translation;
    private final String context;
    private final LanguageCode sourceLanguage;
    private final LanguageCode targetLanguage;
    private final float[] vector = new float[768];
    private final Clock clock;
    private final ReviewCard schedule;
    private KnownWord known;
    private Material material;
    private VocabularyTopic topic;
    private DictionaryEntry entry;
    private ExplanationCache explanation;

    public SavedWord(UUID id, String word, String translation, String context,
                     LanguageCode sourceLanguage, LanguageCode targetLanguage, Clock clock) {
        this.id = Objects.requireNonNull(id);
        this.word = Objects.requireNonNull(word);
        this.translation = Objects.requireNonNull(translation);
        this.context = Objects.requireNonNull(context);
        this.sourceLanguage = Objects.requireNonNull(sourceLanguage);
        this.targetLanguage = Objects.requireNonNull(targetLanguage);
        this.clock = Objects.requireNonNull(clock);
        this.schedule = new ReviewCard(id, clock);
    }

    /**
     * створити(...) з діаграми ЛР2, розширене параметром Clock (правило: час лише через Clock).
     * Ідентифікатор виводиться з вмісту (без випадкових чисел): однакове слово дає однаковий id.
     */
    public static SavedWord create(String word, String translation, String context,
                                   LanguageCode sourceLanguage, LanguageCode targetLanguage, Clock clock) {
        String key = String.join("\u0000", word, translation, context, sourceLanguage.code(), targetLanguage.code());
        return new SavedWord(UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8)),
                word, translation, context, sourceLanguage, targetLanguage, clock);
    }

    public UUID id() { return id; }
    public String word() { return word; }
    public String translation() { return translation; }
    public String context() { return context; }
    public LanguageCode sourceLanguage() { return sourceLanguage; }
    public LanguageCode targetLanguage() { return targetLanguage; }
    public ReviewCard schedule() { return schedule; }
    public Optional<KnownWord> known() { return Optional.ofNullable(known); }
    public Optional<Material> material() { return Optional.ofNullable(material); }
    public void setMaterial(Material material) { this.material = material; }
    public Optional<VocabularyTopic> topic() { return Optional.ofNullable(topic); }
    public Optional<DictionaryEntry> entry() { return Optional.ofNullable(entry); }
    public void setEntry(DictionaryEntry entry) { this.entry = entry; }
    public Optional<ExplanationCache> explanation() { return Optional.ofNullable(explanation); }
    public void setExplanation(ExplanationCache explanation) { this.explanation = explanation; }

    /** прикріпитиДоТеми(тема): проста прив'язка. */
    public void attachToTopic(VocabularyTopic topic) {
        this.topic = Objects.requireNonNull(topic);
    }

    /** T11 позначитиВідомим(): додає ВідомеСлово, картка лишається; повторне позначення відхиляється. */
    public KnownWord markKnown() {
        if (known != null) {
            throw new TransitionRejectedException("Слово вже позначене відомим");
        }
        schedule.markKnown();
        known = new KnownWord(UUID.nameUUIDFromBytes((id + "/known").getBytes(StandardCharsets.UTF_8)),
                word, sourceLanguage, Origin.MARKED, clock.instant());
        return known;
    }

    /** T12 видалити(): картка переходить у кінцевий стан; ВідомеСлово лишається в профілі. */
    public void remove() {
        schedule.remove();
    }

    public Audio pronounce(Accent accent) { throw stub("pronounce", "потребує мережі або сервісу озвучення"); }
    public List<SavedWord> similarByMeaning(int n) { throw stub("similarByMeaning", "потребує векторного сховища"); }
    public KnownWord countAsFamiliar() { throw stub("countAsFamiliar", "поведінку не задано моделями"); }

    private static StubNotImplementedException stub(String method, String reason) {
        return new StubNotImplementedException("Заглушка SavedWord." + method + ": " + reason);
    }
}
