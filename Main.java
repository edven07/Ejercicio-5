public class Main {
    public static void main(String[] args) {
        ProcessScheduler scheduler = new ProcessScheduler();
        ConsoleView view = new ConsoleView();
        ProcessController controller = new ProcessController(scheduler, view);
        controller.start();
    }
}