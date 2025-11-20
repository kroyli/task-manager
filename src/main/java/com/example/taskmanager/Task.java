package com.example.taskmanager;

public class Task {
    private int id;
    private String title;
    private TaskStatus status;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = TaskStatus.OPEN;
    }

    public int getId() { return id; }

    public String getTitle() { return title; }

    public TaskStatus getStatus() { return status; }

    public void complete() { this.status = TaskStatus.DONE; }

    @Override
    public String toString() {
        return id + ": " + title + " [" + status + "]";
    }
}
