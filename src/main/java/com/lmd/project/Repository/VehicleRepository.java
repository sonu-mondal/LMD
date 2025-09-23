package com.lmd.project.Repository;

import com.lmd.project.Entity.Vehicle;
import com.lmd.project.Enums.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // Additional query methods can be defined here if needed
   // List<Vehicle> findByStatus(VehicleStatus status);

}
