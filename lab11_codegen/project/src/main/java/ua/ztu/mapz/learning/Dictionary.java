package ua.ztu.mapz.learning;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Словник користувача. Загальний ліміт слів є передумовою операції додавання, а не інваріантом класу
 * (ЛР7, Z: ДодатиСлово).
 */
public class Dictionary {
    /** МАКС_СЛІВ. */
    public static final int MAX_WORDS = 100;

    private final List<SavedWord> words = new ArrayList<>();

    /** ДодатиСлово: передумови «слова ще немає» і «слів менше за ліміт»; при відмові словник не змінюється. */
    public void addWord(SavedWord word) {
        Objects.requireNonNull(word);
        if (word.schedule().state() == ReviewState.REMOVED) {
            throw new IllegalArgumentException("Вилучене слово не можна додати до словника");
        }
        if (words.contains(word) || words.stream().anyMatch(w -> w.id().equals(word.id()))) {
            throw new IllegalArgumentException("Слово вже є у словнику");
        }
        if (words.size() >= MAX_WORDS) {
            throw new WordLimitReachedException("Досягнуто ліміт слів: " + MAX_WORDS);
        }
        words.add(word);
        checkInvariants();
    }

    /** Інваріанти словника (ЛР7): слова не повторюються за id; у словнику немає слів зі станом REMOVED. Ліміт сюди не входить. */
    private void checkInvariants() {
        if (words.stream().map(SavedWord::id).distinct().count() != words.size()) {
            throw new IllegalStateException("Порушено інваріант: id слів у словнику мають бути різними");
        }
        if (words.stream().anyMatch(w -> w.schedule().state() == ReviewState.REMOVED)) {
            throw new IllegalStateException("Порушено інваріант: у словнику немає вилучених слів");
        }
    }

    /** ВидалитиСлово: T12; ВідомеСлово лишається. */
    public void removeWord(SavedWord word) {
        if (!words.contains(word)) {
            throw new IllegalArgumentException("Слова немає у словнику");
        }
        word.remove();
        words.remove(word);
    }

    public List<SavedWord> words() { return List.copyOf(words); }
    public int size() { return words.size(); }
}
