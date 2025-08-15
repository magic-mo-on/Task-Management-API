package com.example.taskapi.service;

import com.example.taskapi.dto.TaskDtos.TaskRequest;
import com.example.taskapi.model.Task;
import com.example.taskapi.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Task create(TaskRequest req) {
        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setPriority(req.getPriority());
        t.setStatus(req.getStatus());
        t.setDueAt(req.getDueAt());
        return repository.save(t);
    }

    @Transactional(readOnly = true)
    public Task get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task %d not found".formatted(id)));
    }

    @Transactional
    public Task update(Long id, TaskRequest req) {
        Task t = get(id);
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setPriority(req.getPriority());
        t.setStatus(req.getStatus());
        t.setDueAt(req.getDueAt());
        return repository.save(t);
    }

    @Transactional
    public Task patchStatus(Long id, Task.Status status) {
        Task t = get(id);
        t.setStatus(status);
        return repository.save(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Task %d not found".formatted(id));
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<Task> list(Task.Status status, Pageable pageable) {
        if (status != null) {
            return repository.findAllByStatus(status, pageable);
        }
        return repository.findAll(pageable);
    }
}
