package com.felipe.gerenciadortarefas.repository;

import com.felipe.gerenciadortarefas.model.Priority;
import com.felipe.gerenciadortarefas.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TaskRepository extends JpaRepository<Task, Long>{

    Page<Task> findByPriority(Priority priority, Pageable pageable);

    Page<Task> findByCompleted(boolean completed, Pageable pageable);

    Page<Task> findByPriorityAndCompleted(Priority priority, boolean completed, Pageable pageable);
}
