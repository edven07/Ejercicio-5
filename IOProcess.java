public class IOProcess extends Process {
    private String ioDevice;
    private int ioWaitTime;
    private int remainingWait;

    public IOProcess(String name, String ioDevice, int ioWaitTime) {
        super(name);
        this.ioDevice = ioDevice;
        this.ioWaitTime = Math.max(0, ioWaitTime);
        this.remainingWait = 0;
        setState(ProcessState.READY);
    }

    @Override
    public void execute() {
        if (getState() == ProcessState.TERMINATED) return;

        if (remainingWait > 0) {
            setState(ProcessState.BLOCKED);
            remainingWait--;
            if (remainingWait == 0) setState(ProcessState.TERMINATED);
            return;
        }

        setState(ProcessState.RUNNING);
        remainingWait = ioWaitTime;
        setState(ProcessState.BLOCKED);
    }

    @Override
    public void execute(int quantum) {
        if (remainingWait > 0) {
            remainingWait = Math.max(0, remainingWait - quantum);
            if (remainingWait == 0) setState(ProcessState.TERMINATED);
            else setState(ProcessState.BLOCKED);
        } else {
            execute();
        }
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [IO dev=%s remaining=%d]", ioDevice, remainingWait);
    }
}
