package com.felipe.gerenciadortarefas.service;

import com.felipe.gerenciadortarefas.exception.NotFoundException;
import com.felipe.gerenciadortarefas.model.Priority;
import com.felipe.gerenciadortarefas.model.Task;
import com.felipe.gerenciadortarefas.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public Task getTaskOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task with id " + id + " not found"));
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updated) {
        Task task = getTaskOrThrow(id);
        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setPriority(updated.getPriority());
        task.setCompleted(updated.isCompleted());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = getTaskOrThrow(id);
        taskRepository.delete(task);
    }

    public Page<Task> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    public Page<Task> searchTasks(Priority priority, Boolean completed, Pageable pageable) {
        if (priority != null && completed != null) {
            return taskRepository.findByPriorityAndCompleted(priority, completed, pageable);
        } else if (priority != null) {
            return taskRepository.findByPriority(priority, pageable);
        } else if (completed != null) {
            return taskRepository.findByCompleted(completed, pageable);
        }
        return taskRepository.findAll(pageable);
    }

    public Task markCompleted(Long id) {
        Task task = getTaskOrThrow(id);
        task.setCompleted(true);
        return taskRepository.save(task);
    }

    public Task reopen(Long id) {
        Task task = getTaskOrThrow(id);
        task.setCompleted(false);
        return taskRepository.save(task);
    }
}
