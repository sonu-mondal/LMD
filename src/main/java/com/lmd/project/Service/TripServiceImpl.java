package com.lmd.project.Service;

import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Trip;
import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Enums.TripStatus;
import com.lmd.project.Exceptions.DriverNotFoundException;
import com.lmd.project.Exceptions.InvalidTripDataException;
import com.lmd.project.Exceptions.TripNotFoundException;
import com.lmd.project.Repository.TripRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
// TripService: creates trip, assigns driver, generates tasks

@Service
@Transactional
public class TripServiceImpl {//implements TripService{
    @Autowired
    private TripRepository tripRepository;
    @Autowired
    private DriverServiceImpl driverService;
    @Autowired
    private TaskServiceImpl  taskService;


    public Trip getTrip(Long tripId) throws TripNotFoundException {
        return tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException("Trip Not found: ", tripId));
    }

    @Transactional
    public Trip updateTrip(Long tripId, Trip updated) throws TripNotFoundException {
        Trip existing = getTrip(tripId);
        existing.setTimeSlot(updated.getTimeSlot());
        existing.setPickupAddress(updated.getPickupAddress());
        // optionally reassign driver or regenerate stops/tasks here
        return existing;
    }

    public List<Trip> listTrips() {
        return tripRepository.findAll();
    }

  //method just to create a trip
    public Trip createTrip(Trip trip) throws DriverNotFoundException, InvalidTripDataException {
        // Validate trip data
        if (trip.getTimeSlot() == null || trip.getPickupAddress() == null) {
            throw new InvalidTripDataException("Invalid trip data: Time slot and pickup address are required.");
        }

        // Assign an available driver
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            throw new InvalidTripDataException("No available drivers to assign to the trip.");
        }
        Driver assignedDriver = availableDrivers.get(0); // Simple assignment logic; could be improved
        assignedDriver.setStatus(DriverStatus.BUSY);
        trip.setDriver(assignedDriver);

        // Set initial trip status
        trip.setTripStatus(TripStatus.IN_PROGRESS);

        // Save the trip
        Trip savedTrip = tripRepository.save(trip);

        // Generate tasks for the trip
        taskService.generateTasks(savedTrip, assignedDriver);

        return savedTrip;
    }


   /* public void deleteTrip(Long id) throws TripNotFoundException {
        Trip existing = getTrip(id);
        //existing.setStatus(TripStatus.CANCELLED);
        tripRepository.save(existing);
    }*/

   /* @Transactional
    public Trip updateTripStatus(Long id, TripStatus status) {
        Trip existing = getTrip(id);
        existing.setStatus(status);
        return existing;
    }*/


}
