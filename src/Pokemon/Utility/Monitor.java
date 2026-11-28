package Pokemon.Utility;

public class Monitor {
    private boolean isArenaWaiting = false;
    private boolean isTurnFinished = false;

    public synchronized void doWait() throws InterruptedException{
        if (isTurnFinished) {
            // System.out.println("Arena : turn already finished");
            isTurnFinished = false;
            return;
        }
        // System.out.println("Arena : turn is not yet finished");
        isArenaWaiting = true;
        this.wait();
        // System.out.println("Arena : turn is finally finished");
    }

    public synchronized void doNotify() {
        if (!isArenaWaiting) {
            // System.out.println("No Arena waiting");
            isTurnFinished = true;
            return;
        }
        // System.out.println("Arena waiting");
        this.notify();
        // System.out.println("Arena notified");
    }
}
