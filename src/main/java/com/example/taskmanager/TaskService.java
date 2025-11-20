package com.example.taskmanager;

import java.util.List;

public class TaskService {
    private final TaskRepository repository = new TaskRepository();

    public Task create(String title) {
        return repository.addTask(title);
    }

    public List<Task> list() {
        return repository.findAll();
    }

    public boolean complete(int id) {
        Task t = repository.findById(id);
        if (t == null) return false;
        t.complete();
        return true;
    }

    public void delete(int id) {
        repository.delete(id);
    }
}
