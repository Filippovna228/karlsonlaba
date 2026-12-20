public class Karlson extends Character
        implements SignalReceiver {

    private int receivedSignals;

    public Karlson() {
        super("Карлсон");
        receivedSignals = 0;
    }

    public void getAngry() {
        changeMood(new AngryMood());
        speak("Я разозлился!");
    }

    public void flyToHouse() {
        changeLocation(new Roof());
        changeLocation(new House("Карлсон"));

        speak("Я улетел в свой домик на крыше.");
    }

    public void receiveSignal() {

        receivedSignals++;

        speak("Получил сигнал №" + receivedSignals);

        if (receivedSignals == 2) {
            returnToMalysh();
        } else {
            speak("Пока останусь в домике.");
        }
    }

    @Override
    public void receiveSignal(Signal signal)
            throws SignalException {

        if (signal == null || signal.type() == null) {
            throw new SignalException("Пустой тип сигнала");
        }

        receiveSignal();
    }

    public void returnToMalysh() {
        changeLocation(new NearMalysh());
        changeMood(new CalmMood());

        speak("Я вернулся к Малышу!");
    }

    public int getReceivedSignals() {
        return receivedSignals;
    }
}