package com.lmd.project.Repository;

import com.lmd.project.Entity.Task;
import com.lmd.project.Enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
  //  List<Task> findByDriverId(Long driverId);
    // Additional query methods can be defined here if needed
    // Find tasks by driver ID and status
  /*  List<Task> findByDriverId(Long driverId);
    List<Task> findByStatus(TaskStatus status);*/

}
