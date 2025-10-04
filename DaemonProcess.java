public class DaemonProcess extends Process {
    private String serviceName;
    private int runningInterval;
    private int runCount;

    public DaemonProcess(String name, String serviceName, int runningInterval) {
        super(name);
        this.serviceName = serviceName;
        this.runningInterval = Math.max(1, runningInterval);
        this.runCount = 0;
        setState(ProcessState.READY);
    }

    @Override
    public void execute() {
        if (getState() == ProcessState.TERMINATED) return;
        setState(ProcessState.RUNNING);
        performService();
        runCount++;
        if (runCount >= 10) setState(ProcessState.TERMINATED);
        else setState(ProcessState.READY);
    }

    @Override
    public void execute(int quantum) {
        for (int i = 0; i < quantum && getState() != ProcessState.TERMINATED; i++) {
            execute();
        }
    }

    private void performService() {
        
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Daemon %s runCount=%d]", serviceName, runCount);
    }
}
