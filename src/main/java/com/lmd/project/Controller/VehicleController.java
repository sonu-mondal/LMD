package com.lmd.project.Controller;

import com.lmd.project.Service.VehicleServiceImpl;
import com.lmd.project.Entity.Vehicle;
import com.lmd.project.Exceptions.VehicleNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleServiceImpl vehicleService;

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        Vehicle created = vehicleService.createVehicle(vehicle);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{vehicleId}")
    public ResponseEntity<Vehicle> getVehicle(@PathVariable Long vehicleId) throws VehicleNotFoundException {
        Vehicle vehicle = vehicleService.getVehicle(vehicleId);
        return ResponseEntity.ok(vehicle);
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> listVehicles() {
        List<Vehicle> list = vehicleService.listVehicles();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{vehicleId}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable Long vehicleId,
            @RequestBody Vehicle vehicle) throws VehicleNotFoundException {
        Vehicle updated = vehicleService.updateVehicle(vehicleId, vehicle);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long vehicleId) throws VehicleNotFoundException {
        vehicleService.deleteVehicle(vehicleId);
        return ResponseEntity.noContent().build();
    }
/*
    @GetMapping("/active")
    public ResponseEntity<List<Vehicle>> findActiveVehicles() {
        List<Vehicle> active = vehicleService.findActiveVehicles();
        return ResponseEntity.ok(active);
    }*/

}
