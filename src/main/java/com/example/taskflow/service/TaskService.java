package com.example.taskflow.service;
import com.example.taskflow.dto.TaskRequest;
import com.example.taskflow.exception.TaskNotFoundException;
import com.example.taskflow.model.Task;
import com.example.taskflow.model.TaskStatus;
import com.example.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TaskService {
    private final TaskRepository repository;
    public TaskService(TaskRepository repository) { this.repository = repository; }
    public List<Task> getAll(TaskStatus status) { return status == null ? repository.findAll() : repository.findByStatus(status); }
    public Task getById(Long id) { return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id)); }
    public Task create(TaskRequest request) {
        Task task = new Task(request.getTitle().trim(), request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        return repository.save(task);
    }
    public Task update(Long id, TaskRequest request) {
        Task task = getById(id);
        task.setTitle(request.getTitle().trim());
        task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        return repository.save(task);
    }
    public Task updateStatus(Long id, TaskStatus status) {
        Task task = getById(id); task.setStatus(status); return repository.save(task);
    }
    public void delete(Long id) { Task task = getById(id); repository.delete(task); }
}
