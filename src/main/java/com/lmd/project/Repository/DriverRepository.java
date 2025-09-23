package com.lmd.project.Repository;

import com.lmd.project.Entity.Driver;
import com.lmd.project.Enums.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByStatus(DriverStatus driverStatus);
    // Additional query methods can be defined here if needed
   // List<Driver> findByStatus(DriverStatus status);

}
