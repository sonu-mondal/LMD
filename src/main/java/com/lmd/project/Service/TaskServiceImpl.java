package com.lmd.project.Service;

import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Task;
import com.lmd.project.Entity.Trip;
import com.lmd.project.Enums.TaskStatus;
import com.lmd.project.Exceptions.TaskNotFoundException;
import com.lmd.project.Repository.TaskRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl {
    @Autowired
    private TaskRepository taskRepository;

    @Transactional
    public List<Task> generateTasks(Trip trip,
                                    Driver driver) {
        List<Task> tasks = trip.getStops().stream()
                .map(stop -> {
                    Task t = new Task();
                    t.setTrip(trip);
                    t.setDriver(driver);
                    t.setDescription(
                            stop.getType() + ": " + stop.getAddress() + " (" + stop.getItems() + ")"
                    );
                    t.setStatus(TaskStatus.PENDING);
                    return t;
                })
                .collect(Collectors.toList());
        return taskRepository.saveAll(tasks);
    }

  /* public List<Task> getTasksForDriver(Long driverId) {
        return taskRepository.findByDriverId(driverId);
    }*/

    public List<Task> listTasks() {
        return taskRepository.findAll();
    }
    public Task getTask(Long taskId) throws TaskNotFoundException {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task", taskId));
    }

    @Transactional
    public Task updateTaskStatus(Long taskId, TaskStatus status) throws TaskNotFoundException {
        Task existing = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task", taskId));
        existing.setStatus(status);
        return existing;
    }

    //delete task by ID
    @Transactional
    public void deleteTask(Long taskId) throws TaskNotFoundException {
        Task existing = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task", taskId));
        taskRepository.delete(existing);
    }

    //assign task to a driver
    @Transactional
    public Task assignTaskToDriver(Long taskId, Driver driver) throws TaskNotFoundException {
        Task task = getTask(taskId);
        if (task.getStatus() != TaskStatus.PENDING) {
            throw new IllegalStateException("Task is not available for assignment");
        }
        task.setDriver(driver);
        task.setStatus(TaskStatus.IN_PROGRESS);
        return taskRepository.save(task);
    }

}
