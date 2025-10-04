import java.util.List;

public interface ProcessView {
    void showMenu();
    int readOption();
    String[] readProcessDataForType(String type);
    void showProcessList(List<Process> list);
    void showMessage(String msg);
}