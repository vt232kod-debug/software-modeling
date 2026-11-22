package ua.ztu.mapz.common;

/** Явна заглушка: метод передбачений моделлю, але є інфраструктурним або не заданим моделлю. */
public class StubNotImplementedException extends UnsupportedOperationException {
    public StubNotImplementedException(String message) {
        super(message);
    }
}
