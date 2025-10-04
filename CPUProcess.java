public class CPUProcess extends Process {
    private int cpuBurst;
    private int computations;

    public CPUProcess(String name, int cpuBurst) {
        super(name);
        this.cpuBurst = Math.max(0, cpuBurst);
        this.computations = 0;
        setState(ProcessState.READY);
    }

    public CPUProcess(int pid, String name, int cpuBurst) {
        super(pid, name);
        this.cpuBurst = Math.max(0, cpuBurst);
        this.computations = 0;
        setState(ProcessState.READY);
    }

    @Override
    public void execute() {
        if (getState() == ProcessState.TERMINATED) return;
        setState(ProcessState.RUNNING);
        performComputation();
        cpuBurst = Math.max(0, cpuBurst - 1);
        if (cpuBurst == 0) setState(ProcessState.TERMINATED);
        else setState(ProcessState.READY);
    }

    @Override
    public void execute(int quantum) {
        int q = Math.max(1, quantum);
        for (int i = 0; i < q && cpuBurst > 0; i++) {
            performComputation();
            cpuBurst--;
        }
        if (cpuBurst == 0) setState(ProcessState.TERMINATED);
        else setState(ProcessState.READY);
    }

    private void performComputation() {
        computations++;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [CPU burst=%d]", cpuBurst);
    }
}
