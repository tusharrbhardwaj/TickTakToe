import javax.swing.Timer;

class ComputerTurnTimer {
    private Timer timer;

    void start(Runnable playMove) {
        cancel();

        // Wait 550 ms before playing O's move.
        timer = new Timer(550, event -> {
            timer = null;
            playMove.run();
        });
        timer.setRepeats(false);
        timer.start();
    }

    boolean isWaiting() {
        return timer != null;
    }

    void cancel() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }
}
