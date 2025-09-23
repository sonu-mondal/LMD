

package com.lmd.project.Service;
import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Vehicle;
import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Exceptions.DriverNotFoundException;
import com.lmd.project.Exceptions.VehicleNotFoundException;
import com.lmd.project.Repository.DriverRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl {
    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private VehicleServiceImpl vehicleService;

    public Driver createDriver(Driver driver) {
        driver.setStatus(DriverStatus.AVAILABLE);
        return driverRepository.save(driver);
    }

    public Driver getDriver(Long driverId) throws DriverNotFoundException {
        return driverRepository.findById(driverId)
                .orElseThrow(() -> new DriverNotFoundException("Driver", driverId));
    }

    //method to fetch only the available drivers
    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByStatus(DriverStatus.AVAILABLE);
    }

    public List<Driver> listDrivers() {
        return driverRepository.findAll();
    }

    @Transactional
    public Driver updateDriver(Long driverId, Driver updated) throws DriverNotFoundException {
        Driver existing = getDriver(driverId);
        existing.setName(updated.getName());
        existing.setStatus(updated.getStatus());
        existing.setVehicle(updated.getVehicle());
        return existing;
    }

    public void deleteDriver(Long driverId) throws DriverNotFoundException {
        Driver existing = getDriver(driverId);
        driverRepository.delete(existing);
    }

    // Method to assign a vehicle to a driver
    public Driver assignVehicleToDriver(Long driverId, Long vehicleId) throws DriverNotFoundException, VehicleNotFoundException {
        Driver driver = getDriver(driverId);
        if(driver.getStatus().equals("BUSY")) {
            throw new IllegalStateException("Driver is not available for assignment");
        }
       // Assuming VehicleService is available to fetch the vehicle
        Vehicle vehicle = vehicleService.getVehicle(vehicleId);
        if (vehicle == null || vehicle.getStatus().equals("INACTIVE")) {
            throw new VehicleNotFoundException("Vehicle", vehicleId);
        }
        driver.setVehicle(vehicle);
        driver.setStatus(DriverStatus.BUSY); // Update status of driver to BUSY
        return driverRepository.save(driver);
    }



  /*  public List<Driver> findAvailableDrivers() {
        return driverRepository.findByStatus(DriverStatus.AVAILABLE);
    }*/

}
