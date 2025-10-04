import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ProcessScheduler {
    private final List<Process> processes;
    private final AtomicInteger nextPid;

    public ProcessScheduler() {
        processes = new ArrayList<>();
        nextPid = new AtomicInteger(1);
    }

    public int getNextPid() {
        return nextPid.getAndIncrement();
    }

    public void addProcess(Process p) {
        if (p.getPid() == 0) p.setPid(getNextPid());
        processes.add(p);
    }

    public boolean removeProcess(int pid) {
        return processes.removeIf(p -> p.getPid() == pid);
    }

    public void executeAll() {
        for (Process p : new ArrayList<>(processes)) {
            if (p.getState() != ProcessState.TERMINATED) p.execute();
        }
        processes.removeIf(p -> p.getState() == ProcessState.TERMINATED);
    }

    public void executeRoundRobin(int quantum) {
        for (Process p : new ArrayList<>(processes)) {
            if (p.getState() != ProcessState.TERMINATED) p.execute(quantum);
        }
        processes.removeIf(p -> p.getState() == ProcessState.TERMINATED);
    }

    public List<Process> getProcesses() {
        return Collections.unmodifiableList(processes);
    }
}
