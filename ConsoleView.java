import java.util.List;
import java.util.Scanner;

public class ConsoleView implements ProcessView {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void showMenu() {
        System.out.println("\n=== Simulador de Procesos ===");
        System.out.println("1. Crear CPUProcess");
        System.out.println("2. Crear IOProcess");
        System.out.println("3. Crear DaemonProcess");
        System.out.println("4. Listar procesos");
        System.out.println("5. Ejecutar todos");
        System.out.println("6. Ejecutar RoundRobin");
        System.out.println("7. Eliminar proceso");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    @Override
    public int readOption() {
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }

    @Override
    public String[] readProcessDataForType(String type) {
        if ("CPU".equalsIgnoreCase(type)) {
            System.out.print("Nombre: "); String n = scanner.nextLine();
            System.out.print("cpuBurst: "); String b = scanner.nextLine();
            return new String[]{n, b};
        } else if ("IO".equalsIgnoreCase(type)) {
            System.out.print("Nombre: "); String n = scanner.nextLine();
            System.out.print("Dispositivo: "); String d = scanner.nextLine();
            System.out.print("ioWait: "); String w = scanner.nextLine();
            return new String[]{n, d, w};
        } else if ("DAEMON".equalsIgnoreCase(type)) {
            System.out.print("Nombre: "); String n = scanner.nextLine();
            System.out.print("Servicio: "); String s = scanner.nextLine();
            System.out.print("Intervalo: "); String r = scanner.nextLine();
            return new String[]{n, s, r};
        }
        return new String[0];
    }

    @Override
    public void showProcessList(List<Process> list) {
        if (list.isEmpty()) System.out.println("No hay procesos.");
        else list.forEach(System.out::println);
    }

    @Override
    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
