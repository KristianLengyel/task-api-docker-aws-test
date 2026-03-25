package com.example.taskapi.controller;

import com.example.taskapi.model.Task;
import com.example.taskapi.service.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        log.info("Health endpoint called");
        return Map.of("status", "ok");
    }

    @GetMapping("/tasks")
    public List<Task> getTasks() {
        log.info("Fetching tasks");
        return taskService.getAll();
    }

    @PostMapping("/tasks")
    public Task createTask(@Valid @RequestBody Task task) {
        log.info("Creating task with title={}", task.getTitle());
        return taskService.create(task);
    }
}
