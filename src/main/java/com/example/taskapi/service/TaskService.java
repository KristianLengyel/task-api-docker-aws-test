package com.example.taskapi.service;

import com.example.taskapi.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public TaskService() {
        tasks.add(new Task(counter.getAndIncrement(), "Learn Docker", false));
        tasks.add(new Task(counter.getAndIncrement(), "Deploy to AWS ECS", false));
    }

    public List<Task> getAll() {
        return tasks;
    }

    public Task create(Task task) {
        Task newTask = new Task(counter.getAndIncrement(), task.getTitle(), task.isDone());
        tasks.add(newTask);
        return newTask;
    }
}
