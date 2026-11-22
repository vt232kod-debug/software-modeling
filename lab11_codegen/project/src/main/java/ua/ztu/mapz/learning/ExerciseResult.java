package ua.ztu.mapz.learning;

import java.util.Objects;

/** Тип «РезультатВправи»: з нього береться оцінка, оцінка = результат.оцінка() (ЛР5). */
public record ExerciseResult(Grade grade) {
    public ExerciseResult {
        Objects.requireNonNull(grade);
    }
}
