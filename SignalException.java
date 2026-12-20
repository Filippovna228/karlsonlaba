public class SignalException extends Exception {

    public SignalException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Ошибка сигнала: " + super.getMessage();
    }
}