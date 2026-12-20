public interface SignalReceiver {

    void receiveSignal(Signal signal)
            throws SignalException;
}