package com.lmd.project.Controller;

import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Trip;
import com.lmd.project.Exceptions.DriverNotFoundException;
import com.lmd.project.Service.DriverServiceImpl;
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

     @Autowired
     private DriverServiceImpl driverService;

    //update a task by ID
    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long taskId,
            @RequestBody Task task) throws TaskNotFoundException {
        Task existing = taskService.getTask(taskId);
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());
        Task updated = taskService.updateTaskStatus(taskId, existing.getStatus());
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTask(@PathVariable Long taskId) throws TaskNotFoundException {
        Task task = taskService.getTask(taskId);
        return ResponseEntity.ok(task);
    }
    @GetMapping
    public ResponseEntity<List<Task>> listTasks() {
        List<Task> tasks = taskService.listTasks();
        return ResponseEntity.ok(tasks);
    }
   /* @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Task>> getTasksForDriver(@PathVariable Long driverId) {
        List<Task> tasks = taskService.getTasksForDriver(driverId);
        return ResponseEntity.ok(tasks);
    }*/
   /* @PostMapping("/generate")
    public ResponseEntity<List<Task>> generateTasks(
            @RequestParam Trip tripId,
            @RequestParam Driver driverId) {
        List<Task> tasks = taskService.generateTasks(tripId, driverId);
        return ResponseEntity.ok(tasks);
    }*/

    //method to delete a task by ID
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) throws TaskNotFoundException {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }

    //method to assign a task to a driver
    @PostMapping("/{taskId}/assign-driver/{driverId}")
    public ResponseEntity<Task> assignDriverToTask(
            @PathVariable Long taskId,
            @PathVariable Long driverId) throws TaskNotFoundException, DriverNotFoundException {
        Task task = taskService.getTask(taskId);
        Driver driver=driverService.getDriver(driverId);
        task.setDriver(driver); // Assuming Task has a driver field
        task.setStatus(TaskStatus.PENDING); // Update status to ASSIGNED
        Task updatedTask = taskService.updateTaskStatus(taskId, task.getStatus());
        return ResponseEntity.ok(updatedTask);
        }


}
