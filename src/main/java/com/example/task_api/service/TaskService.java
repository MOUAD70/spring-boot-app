package com.example.task_api.service;

import com.example.task_api.requests.CreateTaskRequest;
import com.example.task_api.records.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class TaskService {
    private final List<Task> tasks = new CopyOnWriteArrayList<>(List.of(
            new Task(1L, "Learn Spring Boot", true),
            new Task(2L, "Build a REST API", false),
            new Task(3L, "Understand DI", true)
    ));

    public List<Task> getAllTasks() {
        return tasks;
    }

    private long nextId = 4L;
    public Task createTask(CreateTaskRequest request) {
        var newTask = new Task(nextId++, request.title(), false);
        tasks.add(newTask);
        return newTask;
    }
}
