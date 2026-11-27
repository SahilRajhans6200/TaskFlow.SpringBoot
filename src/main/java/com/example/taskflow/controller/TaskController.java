package com.example.taskflow.controller;
import com.example.taskflow.dto.TaskRequest;
import com.example.taskflow.model.Task;
import com.example.taskflow.model.TaskStatus;
import com.example.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service) { this.service = service; }
    @GetMapping public List<Task> getAll(@RequestParam(required = false) TaskStatus status) { return service.getAll(status); }
    @GetMapping("/{id}") public Task getOne(@PathVariable Long id) { return service.getById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Task create(@Valid @RequestBody TaskRequest request) { return service.create(request); }
    @PutMapping("/{id}") public Task update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) { return service.update(id, request); }
    @PatchMapping("/{id}/status") public Task updateStatus(@PathVariable Long id, @Valid @RequestBody StatusRequest request) { return service.updateStatus(id, request.getStatus()); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
    public static class StatusRequest {
        @jakarta.validation.constraints.NotNull(message = "Status is required")
        private TaskStatus status;
        public TaskStatus getStatus() { return status; }
        public void setStatus(TaskStatus status) { this.status = status; }
    }
}
