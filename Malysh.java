public class Malysh extends Character {

    private boolean agrees;
    private int signalCount;

    public Malysh() {
        super("Малыш");
        agrees = false;
        signalCount = 0;
    }

    public void think() {
        speak("Я размышляю над предложением Карлсона.");
    }

    public void disagree() {
        agrees = false;
        speak("Я никогда не соглашусь!");
    }

    public void insist() {
        speak("Я буду стоять на своём!");
    }

    public void sendSignal(Karlson karlson)
            throws SignalException {

        Signal signal = new Signal(SignalType.CALL);

        signalCount++;

        speak("Прилетай скорей!");

        karlson.receiveSignal(signal);
    }

    public int getSignalCount() {
        return signalCount;
    }
}