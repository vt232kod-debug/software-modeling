package ua.ztu.mapz.learning;

/** Додавання слова відхилено: загальний ліміт слів уже досягнуто (передумова ДодатиСлово). */
public class WordLimitReachedException extends RuntimeException {
    public WordLimitReachedException(String message) {
        super(message);
    }
}
