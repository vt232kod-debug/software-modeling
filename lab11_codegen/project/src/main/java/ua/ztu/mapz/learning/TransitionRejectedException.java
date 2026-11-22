package ua.ztu.mapz.learning;

/** Подія, для якої в поточному стані немає переходу; стан не змінюється. */
public class TransitionRejectedException extends RuntimeException {
    public TransitionRejectedException(String message) {
        super(message);
    }
}
