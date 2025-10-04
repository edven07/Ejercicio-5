
public class ProcessController {
    private final ProcessScheduler scheduler;
    private final ProcessView view;

    public ProcessController(ProcessScheduler scheduler, ProcessView view) {
        this.scheduler = scheduler;
        this.view = view;
    }

    public void start() {
        boolean run = true;
        while (run) {
            view.showMenu();
            int opt = view.readOption();
            switch (opt) {
                case 1: createCpu(); break;
                case 2: createIo(); break;
                case 3: createDaemon(); break;
                case 4: view.showProcessList(scheduler.getProcesses()); break;
                case 5: scheduler.executeAll(); view.showMessage("Procesos ejecutados."); break;
                case 6: view.showMessage("Quantum: ");
                        int q = Integer.parseInt(((ConsoleView)view).readProcessDataForType("CPU")[1]);
                        scheduler.executeRoundRobin(q);
                        view.showMessage("RoundRobin ejecutado."); break;
                case 7: view.showMessage("PID a eliminar: ");
                        int pid = Integer.parseInt(((ConsoleView)view).readProcessDataForType("CPU")[1]);
                        scheduler.removeProcess(pid);
                        view.showMessage("Proceso eliminado."); break;
                case 0: run = false; break;
                default: view.showMessage("Opción inválida."); 
            }
        }
    }

    private void createCpu() {
        String[] d = view.readProcessDataForType("CPU");
        int burst = Integer.parseInt(d[1]);
        CPUProcess p = new CPUProcess(d[0], burst);
        scheduler.addProcess(p);
        view.showMessage("CPUProcess creado PID=" + p.getPid());
    }

    private void createIo() {
        String[] d = view.readProcessDataForType("IO");
        int wait = Integer.parseInt(d[2]);
        IOProcess p = new IOProcess(d[0], d[1], wait);
        scheduler.addProcess(p);
        view.showMessage("IOProcess creado PID=" + p.getPid());
    }

    private void createDaemon() {
        String[] d = view.readProcessDataForType("DAEMON");
        int interval = Integer.parseInt(d[2]);
        DaemonProcess p = new DaemonProcess(d[0], d[1], interval);
        scheduler.addProcess(p);
        view.showMessage("Daemon creado PID=" + p.getPid());
    }
}
