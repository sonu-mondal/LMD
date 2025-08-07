package com.lmd.project.Controller;

import com.lmd.project.Service.TaskServiceImpl;
import com.lmd.project.Entity.Task;
import com.lmd.project.Enums.TaskStatus;
import com.lmd.project.Exceptions.TaskNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskServiceImpl taskService;

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Task>> getTasksForDriver(@PathVariable Long driverId) {
        List<Task> tasks = taskService.getTasksForDriver(driverId);
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus status) throws TaskNotFoundException {
        Task updated = taskService.updateTaskStatus(id, status);
        return ResponseEntity.ok(updated);
    }

}
