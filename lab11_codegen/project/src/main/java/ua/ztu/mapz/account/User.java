package ua.ztu.mapz.account;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import ua.ztu.mapz.common.Archive;
import ua.ztu.mapz.common.Email;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.Plan;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.learning.KnownWord;
import ua.ztu.mapz.learning.LevelAssessment;
import ua.ztu.mapz.learning.SavedWord;
import ua.ztu.mapz.learning.VocabularyTopic;
import ua.ztu.mapz.materials.Material;

/**
 * Клас «Користувач» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class User {
    private final UUID id;
    private final Email email;
    private String name;
    private boolean emailConfirmed;
    private final Instant created;
    private final List<UserSetting> settings = new ArrayList<>();
    private Subscription subscription;
    private final List<UsageCounter> counters = new ArrayList<>();
    private final List<Material> materials = new ArrayList<>();
    private final List<SavedWord> words = new ArrayList<>();
    private final List<VocabularyTopic> topics = new ArrayList<>();
    private final List<KnownWord> knownWords = new ArrayList<>();
    private final List<LevelAssessment> assessments = new ArrayList<>();

    public User(UUID id, Email email, String name, Instant created) {
        this.id = Objects.requireNonNull(id);
        this.email = Objects.requireNonNull(email);
        this.name = Objects.requireNonNull(name);
        this.created = Objects.requireNonNull(created);
    }

    public Email email() { return email; }
    public String name() { return name; }
    public void addSetting(UserSetting item) { settings.add(Objects.requireNonNull(item)); }
    public Optional<Subscription> subscription() { return Optional.ofNullable(subscription); }
    public void setSubscription(Subscription subscription) { this.subscription = subscription; }
    public void addCounter(UsageCounter item) { counters.add(Objects.requireNonNull(item)); }
    public void addMaterial(Material item) { materials.add(Objects.requireNonNull(item)); }
    public void addWord(SavedWord item) { words.add(Objects.requireNonNull(item)); }
    public void addTopic(VocabularyTopic item) { topics.add(Objects.requireNonNull(item)); }
    public void addKnownWord(KnownWord item) { knownWords.add(Objects.requireNonNull(item)); }
    public void addAssessment(LevelAssessment item) { assessments.add(Objects.requireNonNull(item)); }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Plan plan() {
        throw new StubNotImplementedException("Заглушка User.plan: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Set<KnownWord> knownProfile(LanguageCode language) {
        throw new StubNotImplementedException("Заглушка User.knownProfile: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public Archive exportData() {
        throw new StubNotImplementedException("Заглушка User.exportData: потребує сховища даних (поза межами фрагмента)");
    }
}
