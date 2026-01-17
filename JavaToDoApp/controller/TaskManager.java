package controller;


import java.util.ArrayList;
import java.util.List;
import model.Task;
public class TaskManager {
    private List<Task> tasks;
    private int nextTaskId;
        public TaskManager() {
        tasks = new ArrayList<>();
        nextTaskId = 1;
    }


    public void addTask(Task task) {
        tasks.add(task);
    }


    public List<Task> getTasks() {
        return tasks;
    }
    public int generateTaskId() {
        return nextTaskId++;
    }
        public void removeTask(int taskId) {
        tasks.removeIf(task -> task.getTaskId() == taskId);
    }
    public void updateTaskStatus(int taskId, String status) {
        for (Task task : tasks) {
            if (task.getTaskId() == taskId) {
                task.setStatus(status);
                break;
            }
        }
    }
}

