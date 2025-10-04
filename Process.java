import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Process {
    private int pid;
    private String name;
    private int priority;
    private ProcessState state;
    private LocalDateTime createdAt;

    public Process(String name) {
        this.name = name;
        this.priority = 0;
        this.state = ProcessState.NEW;
        this.createdAt = LocalDateTime.now();
    }

    public Process(int pid, String name) {
        this(name);
        this.pid = pid;
    }

    public int getPid() { return pid; }
    public void setPid(int pid) { this.pid = pid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public ProcessState getState() { return state; }
    protected void setState(ProcessState state) { this.state = state; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public abstract void execute();

    public void execute(int quantum) {
        for (int i = 0; i < Math.max(1, quantum); i++) {
            if (this.getState() == ProcessState.TERMINATED) break;
            this.execute();
        }
    }

    @Override
    public String toString() {
        return String.format("PID:%d - %s - %s - prio:%d", pid, name, state, priority);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Process)) return false;
        Process p = (Process) o;
        return this.pid == p.pid;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pid);
    }
}