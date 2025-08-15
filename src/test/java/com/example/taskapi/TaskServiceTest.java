package com.example.taskapi;

import com.example.taskapi.dto.TaskDtos.TaskRequest;
import com.example.taskapi.model.Task;
import com.example.taskapi.repository.TaskRepository;
import com.example.taskapi.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TaskServiceTest {

    private TaskRepository repository;
    private TaskService service;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(TaskRepository.class);
        service = new TaskService(repository);
    }

    @Test
    void create_savesTask() {
        TaskRequest req = new TaskRequest();
        req.setTitle("T1");
        req.setDescription("D1");
        req.setPriority(Task.Priority.HIGH);
        req.setStatus(Task.Status.TODO);

        when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task created = service.create(req);
        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(repository).save(captor.capture());

        Task saved = captor.getValue();
        assertEquals("T1", saved.getTitle());
        assertEquals(Task.Priority.HIGH, saved.getPriority());
        assertNotNull(created);
    }

    @Test
    void get_returnsTask() {
        Task t = new Task();
        t.setId(1L);
        t.setTitle("Hello");
        when(repository.findById(1L)).thenReturn(Optional.of(t));

        Task fetched = service.get(1L);
        assertEquals("Hello", fetched.getTitle());
    }
}
