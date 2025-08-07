package com.lmd.project.Controller;


import com.lmd.project.Entity.Trip;
import com.lmd.project.Exceptions.DriverNotFoundException;
import com.lmd.project.Exceptions.InvalidTripDataException;
import com.lmd.project.Exceptions.TripNotFoundException;
import com.lmd.project.Service.TripServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private TripServiceImpl tripService;

    @PostMapping
    public ResponseEntity<Trip> createTrip(@RequestBody Trip trip) throws DriverNotFoundException, InvalidTripDataException {
        Trip created = tripService.createTrip(trip);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTrip(@PathVariable Long id) throws TripNotFoundException {
        Trip trip = tripService.getTrip(id);
        return ResponseEntity.ok(trip);
    }

   /* @GetMapping
    public ResponseEntity<Page<Trip>> listTrips(Pageable pageable) {
        Page<Trip> page = tripService.listTrips(pageable);
        return ResponseEntity.ok(page);
    }*/

    @PutMapping("/{id}")
    public ResponseEntity<Trip> updateTrip(
            @PathVariable Long id,
            @RequestBody Trip trip) throws TripNotFoundException {
        Trip updated = tripService.updateTrip(id, trip);
        return ResponseEntity.ok(updated);
    }

   /* @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
        return ResponseEntity.noContent().build();
    }*/

    /*@PatchMapping("/{id}/status")
    public ResponseEntity<Trip> updateTripStatus(
            @PathVariable Long id,
            @RequestParam TripStatus status) {
        Trip updated = tripService.updateTripStatus(id, status);
        return ResponseEntity.ok(updated);
    }*/







}
