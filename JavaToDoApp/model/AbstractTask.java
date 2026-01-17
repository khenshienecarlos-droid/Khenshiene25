package model;

public abstract class AbstractTask {
    private int taskId;
    private String taskName;
    private String taskDescription;

    public AbstractTask(int taskId, String taskName, String taskDescription) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public abstract String getStatus();

    public abstract void setStatus(String status);
}