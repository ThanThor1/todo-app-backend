package com.example.backend.controller;

import com.example.backend.model.Task;
import com.example.backend.model.User;
import com.example.backend.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;
    private Long getCurrentUserId() {
        return (Long) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAll() {
        return ResponseEntity.ok(taskService.getAllTasks(getCurrentUserId()));
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task task) {
        User currentUser = new User();
        currentUser.setId(getCurrentUserId());
        return ResponseEntity.ok(taskService.createTask(task, currentUser));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestParam("newStatus") String status) {
        try {
            return ResponseEntity.ok(taskService.updateTaskStatus(id, status, getCurrentUserId()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            taskService.deleteTask(id, getCurrentUserId());
            return ResponseEntity.ok("Xóa thành công!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(e.getMessage());
        }
    }
}