package com.lmd.project.Controller;

import com.lmd.project.Exceptions.VehicleNotFoundException;
import com.lmd.project.Service.DriverServiceImpl;
import com.lmd.project.Entity.Driver;
import com.lmd.project.Exceptions.DriverNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/drivers")
public class DriverController {
    @Autowired
    private DriverServiceImpl driverService;

    @PostMapping
    public ResponseEntity<Driver> createDriver(@RequestBody Driver driver) {
        Driver created = driverService.createDriver(driver);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{driverId}")
    public ResponseEntity<Driver> getDriver(@PathVariable Long driverId) throws DriverNotFoundException {
        Driver driver = driverService.getDriver(driverId);
        return ResponseEntity.ok(driver);
    }

    @GetMapping
    public ResponseEntity<List<Driver>> listDrivers() {
        List<Driver> drivers = driverService.listDrivers();
        return ResponseEntity.ok(drivers);
    }

    // Method to fetch only the available drivers
    @GetMapping("/available")
    public ResponseEntity<List<Driver>> getAvailableDrivers() {
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        return ResponseEntity.ok(availableDrivers);
    }
    @PostMapping("/{driverId}/assign-vehicle/{vehicleId}")
    public ResponseEntity<Driver> assignVehicleToDriver(
            @PathVariable Long driverId,
            @PathVariable Long vehicleId) throws DriverNotFoundException, VehicleNotFoundException {
        Driver updatedDriver = driverService.assignVehicleToDriver(driverId, vehicleId);
        return ResponseEntity.ok(updatedDriver);
    }

    @PutMapping("/{driverId}")
    public ResponseEntity<Driver> updateDriver(
            @PathVariable Long driverId,
            @RequestBody Driver driver) throws DriverNotFoundException {
        Driver updated = driverService.updateDriver(driverId, driver);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{driverId}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long driverId) throws DriverNotFoundException {
        driverService.deleteDriver(driverId);
        return ResponseEntity.noContent().build();
    }

  /*  @GetMapping("/available")
    public ResponseEntity<List<Driver>> findAvailableDrivers() {
        List<Driver> available = driverService.findAvailableDrivers();
        return ResponseEntity.ok(available);
    }*/

}
