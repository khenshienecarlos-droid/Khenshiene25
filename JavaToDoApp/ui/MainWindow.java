package ui;

import controller.TaskManager;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Task;

public class MainWindow extends JFrame {

    private TaskManager taskManager;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JButton addTaskButton;
    private JButton deleteTaskButton;


    private TaskFormWindow taskFormWindow;

        public MainWindow(TaskManager taskManager) {
        this.taskManager = taskManager;

        setTitle("To-Do List Application");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }
        private void initComponents() {
        addTaskButton = new JButton("Add Task");
        deleteTaskButton = new JButton("Delete Task");

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(addTaskButton);
        topPanel.add(deleteTaskButton);

        add(topPanel, BorderLayout.NORTH);

        
        String[] columnNames = {"Task ID", "Task Name", " Task Description", "Status"};
        

        tableModel = new DefaultTableModel(columnNames, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return column ==3; 
            }
        };
        taskTable = new JTable(tableModel);
       taskTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        if (e.getClickCount() == 2) {
            int row = taskTable.rowAtPoint(e.getPoint());
            int col = taskTable.columnAtPoint(e.getPoint());
         if (row >= 0 && col == 2) {
                Object value = taskTable.getValueAt(row, col);

                JTextArea textArea = new JTextArea(value.toString());
                textArea.setWrapStyleWord(true);
                textArea.setLineWrap(true);
                textArea.setEditable(false);

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(300, 200));

                JOptionPane.showMessageDialog(
                        MainWindow.this,
                        scrollPane,
                        "Task Description",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }
});



        String[] statusOptions = {"NOT STARTED", "ONGOING", "DONE"};

        JComboBox<String> statusComboBox = new JComboBox<>(statusOptions);
taskTable.getColumnModel()
         .getColumn(3)
         .setCellEditor(new DefaultCellEditor(statusComboBox));

        JScrollPane scrollPane = new JScrollPane(taskTable);
        add(scrollPane, BorderLayout.CENTER);

        refreshTable();
        tableModel.addTableModelListener(e -> {
            int row = e.getFirstRow();
            int column = e.getColumn();

            if (column == 3 && row >= 0) {
                int taskId = (int) tableModel.getValueAt(row, 0);
                String newStatus = (String) tableModel.getValueAt(row, 3);

                taskManager.updateTaskStatus(taskId, newStatus);
            }
        });
        

        addTaskButton.addActionListener(e -> openTaskForm());
        deleteTaskButton.addActionListener(e -> deleteSelectedTask());
        }

private void deleteSelectedTask() {
    int selectedRow = taskTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a task to delete.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this task?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    int taskId = (int) tableModel.getValueAt(selectedRow, 0);
    taskManager.removeTask(taskId);

    refreshTable();
}
        
            public void refreshTable() {
        tableModel.setRowCount(0); 

        for (Task task : taskManager.getTasks()) {
            Object[] row = { task.getTaskId(), task.getTaskName(), task.getTaskDescription(), task.getStatus() };
            tableModel.addRow(row);
        }
    }
        private void openTaskForm() {
        if (taskFormWindow == null || !taskFormWindow.isDisplayable()) {
            taskFormWindow = new TaskFormWindow(this, taskManager);
            taskFormWindow.setVisible(true);
        } else {
            taskFormWindow.toFront();
        }
    }
}
