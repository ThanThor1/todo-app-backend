package com.example.backend.service;

import com.example.backend.model.Task;
import com.example.backend.model.User;
import com.example.backend.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public List<Task> getAllTasks(Long userId) {
        return taskRepository.findByUserId(userId);
    }


    @Transactional
    public Task createTask(Task task, User currentUser) {
        task.setStatus("TODO");
        task.setUser(currentUser);
        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTaskStatus(Long id, String newStatus, Long userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy công việc!"));

        if (!task.getUser().getId().equals(userId)) {
            throw new RuntimeException("Bạn không có quyền chỉnh sửa công việc của người khác!");
        }

        task.setStatus(newStatus.toUpperCase());
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id, Long userId) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy công việc để xóa!"));
        if (!task.getUser().getId().equals(userId)) {
            throw new RuntimeException("Bạn không có quyền xóa công việc của người khác!");
        }

        taskRepository.delete(task);
    }
}