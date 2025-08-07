package com.lmd.project.Service;

import com.lmd.project.Entity.Vehicle;
import com.lmd.project.Enums.VehicleStatus;
import com.lmd.project.Exceptions.VehicleNotFoundException;
import com.lmd.project.Repository.VehicleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl {
    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle createVehicle(Vehicle vehicle) {
        vehicle.setStatus(VehicleStatus.ACTIVE);
        return vehicleRepository.save(vehicle);
    }

    public Vehicle getVehicle(Long id) throws VehicleNotFoundException {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle", id));
    }

    public List<Vehicle> listVehicles() {
        return vehicleRepository.findAll();
    }

    @Transactional
    public Vehicle updateVehicle(Long id, Vehicle updated) throws VehicleNotFoundException {
        Vehicle existing = getVehicle(id);
        existing.setType(updated.getType());
        existing.setCapacity(updated.getCapacity());
        existing.setStatus(updated.getStatus());
        return existing;
    }

    public void deleteVehicle(Long id) throws VehicleNotFoundException {
        Vehicle existing = getVehicle(id);
        vehicleRepository.delete(existing);
    }

    public List<Vehicle> findActiveVehicles() {
        return vehicleRepository.findByStatus(VehicleStatus.ACTIVE);
    }

}
