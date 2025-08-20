package com.felipe.gerenciadortarefas.controller;

import com.felipe.gerenciadortarefas.model.Priority;
import com.felipe.gerenciadortarefas.model.Task;
import com.felipe.gerenciadortarefas.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public Task createTask(@Valid @RequestBody Task task) {
        return taskService.saveTask(task);
    }

    @GetMapping
    public Page<Task> getAllTasks(
            @PageableDefault(sort = "creationDate", direction = Sort.Direction.DESC, size = 10)
            Pageable pageable) {
        return taskService.getAllTasks(pageable);
    }

    @GetMapping("/search")
    public Page<Task> searchTasks(
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) Boolean completed,
            @PageableDefault(sort = "creationDate", direction = Sort.Direction.DESC, size = 10)
            Pageable pageable) {
        return taskService.searchTasks(priority, completed, pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskOrThrow(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task updatedTask) {
        return ResponseEntity.ok(taskService.updateTask(id, updatedTask));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> complete(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.markCompleted(id));
    }

    @PatchMapping("/{id}/reopen")
    public ResponseEntity<Task> reopen(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.reopen(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
