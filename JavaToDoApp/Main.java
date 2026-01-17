import controller.TaskManager;
import javax.swing.SwingUtilities;
import ui.MainWindow;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TaskManager taskManager = new TaskManager();
            MainWindow mainWindow = new MainWindow(taskManager);
            mainWindow.setVisible(true);
        });

    }
}
