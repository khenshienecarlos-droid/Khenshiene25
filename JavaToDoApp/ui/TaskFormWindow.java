package ui;
import controller.TaskManager;
import java.awt.*;
import javax.swing.*;
import model.Task;

public class TaskFormWindow extends JFrame {
    private TaskManager taskManager;
    private MainWindow mainWindow;

    private JTextField txtTaskId;
    private JTextField txtTaskName;
    private JTextArea txtTaskDescription;
    private JComboBox<String> cmbStatus;
    private JButton btnSave;

    public TaskFormWindow(MainWindow mainWindow, TaskManager taskManager) {
        this.mainWindow = mainWindow;
        this.taskManager = taskManager;

        setTitle("Add New Task");
        setSize(400, 300);
        setLocationRelativeTo(mainWindow);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(11,11));

       
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Task ID:"), gbc);

        txtTaskId = new JTextField();
        txtTaskId.setEditable(false);
        txtTaskId.setText(String.valueOf(taskManager.generateTaskId()));

        gbc.gridx = 1;
        formPanel.add(txtTaskId, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Task Name:"), gbc);

        txtTaskName = new JTextField();

        gbc.gridx = 1;
        formPanel.add(txtTaskName, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(new JLabel("Task Description:"), gbc);

        txtTaskDescription = new JTextArea(4, 20);
        JScrollPane descScroll = new JScrollPane(txtTaskDescription);

        gbc.gridx = 1;
        formPanel.add(descScroll, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(new JLabel("Status:"), gbc);

        String[] statuses = { "NOT STARTED", "ONGOING", "DONE" };
        cmbStatus = new JComboBox<>(statuses);

        gbc.gridx = 1;
        formPanel.add(cmbStatus, gbc);

        add(formPanel, BorderLayout.CENTER);

        btnSave = new JButton("Save Task");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        add(buttonPanel, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> saveTask());
    }
        private void saveTask() {
        String name = txtTaskName.getText().trim();
        String description = txtTaskDescription.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Task Name is required.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int taskId = Integer.parseInt(txtTaskId.getText());

        String status;
        switch (cmbStatus.getSelectedIndex()) {
            case 1:
                status = Task.ONGOING;
                break;
            case 2:
                status = Task.DONE;
                break;
            default:
                status = Task.NOT_STARTED;
        }

        Task task = new Task(taskId, name, description, status);
        taskManager.addTask(task);

        mainWindow.refreshTable();
        dispose();
    }
}





    
      