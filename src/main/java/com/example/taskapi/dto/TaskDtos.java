package com.example.taskapi.dto;

import com.example.taskapi.model.Task;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class TaskDtos {

    public static class TaskRequest {
        @NotBlank(message = "title is required")
        @Size(max = 255, message = "title max length is 255")
        private String title;

        @Size(max = 2000, message = "description max length is 2000")
        private String description;

        @NotNull(message = "status is required")
        private Task.Status status = Task.Status.TODO;

        @NotNull(message = "priority is required")
        private Task.Priority priority = Task.Priority.MEDIUM;

        private LocalDateTime dueAt;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Task.Status getStatus() { return status; }
        public void setStatus(Task.Status status) { this.status = status; }
        public Task.Priority getPriority() { return priority; }
        public void setPriority(Task.Priority priority) { this.priority = priority; }
        public LocalDateTime getDueAt() { return dueAt; }
        public void setDueAt(LocalDateTime dueAt) { this.dueAt = dueAt; }
    }

    public static class TaskResponse {
        private Long id;
        private String title;
        private String description;
        private Task.Status status;
        private Task.Priority priority;
        private LocalDateTime dueAt;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public TaskResponse() {}
        public TaskResponse(Long id, String title, String description, Task.Status status,
                            Task.Priority priority, LocalDateTime dueAt, LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.id = id; this.title = title; this.description = description;
            this.status = status; this.priority = priority;
            this.dueAt = dueAt; this.createdAt = createdAt; this.updatedAt = updatedAt;
        }

        // getters/setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Task.Status getStatus() { return status; }
        public void setStatus(Task.Status status) { this.status = status; }
        public Task.Priority getPriority() { return priority; }
        public void setPriority(Task.Priority priority) { this.priority = priority; }
        public LocalDateTime getDueAt() { return dueAt; }
        public void setDueAt(LocalDateTime dueAt) { this.dueAt = dueAt; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
        public LocalDateTime getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    }

    public static class StatusPatch {
        @NotNull
        private Task.Status status;
        public Task.Status getStatus() { return status; }
        public void setStatus(Task.Status status) { this.status = status; }
    }
}
