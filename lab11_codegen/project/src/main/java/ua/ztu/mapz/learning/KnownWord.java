package ua.ztu.mapz.learning;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.StubNotImplementedException;

/** Клас «ВідомеСлово» з діаграми класів ЛР2. Належить профілю лексики користувача. */
public class KnownWord {
    private final UUID id;
    private final String word;
    private final LanguageCode language;
    private final Origin origin;
    private final Instant added;

    public KnownWord(UUID id, String word, LanguageCode language, Origin origin, Instant added) {
        this.id = Objects.requireNonNull(id);
        this.word = Objects.requireNonNull(word);
        this.language = Objects.requireNonNull(language);
        this.origin = Objects.requireNonNull(origin);
        this.added = Objects.requireNonNull(added);
    }

    public String word() { return word; }
    public LanguageCode language() { return language; }
    public Origin origin() { return origin; }
    public UUID id() { return id; }

    /** виведене(): слово виведене з оцінки рівня. */
    public boolean isDerived() {
        return origin == Origin.DERIVED;
    }

    /** Явна заглушка: поведінку скасувати() моделі не задають. */
    public void cancel() {
        throw new StubNotImplementedException("Заглушка KnownWord.cancel: поведінку не задано моделями");
    }
}
