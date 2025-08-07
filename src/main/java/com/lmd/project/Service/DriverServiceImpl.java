

package com.lmd.project.Service;
import com.lmd.project.Entity.Driver;
import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Exceptions.DriverNotFoundException;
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

    public Driver createDriver(Driver driver) {
        driver.setStatus(DriverStatus.AVAILABLE);
        return driverRepository.save(driver);
    }

    public Driver getDriver(Long id) throws DriverNotFoundException {
        return driverRepository.findById(id)
                .orElseThrow(() -> new DriverNotFoundException("Driver", id));
    }

    public List<Driver> listDrivers() {
        return driverRepository.findAll();
    }

    @Transactional
    public Driver updateDriver(Long id, Driver updated) throws DriverNotFoundException {
        Driver existing = getDriver(id);
        existing.setName(updated.getName());
        existing.setStatus(updated.getStatus());
        existing.setVehicle(updated.getVehicle());
        return existing;
    }

    public void deleteDriver(Long id) throws DriverNotFoundException {
        Driver existing = getDriver(id);
        driverRepository.delete(existing);
    }

    public List<Driver> findAvailableDrivers() {
        return driverRepository.findByStatus(DriverStatus.AVAILABLE);
    }

}
