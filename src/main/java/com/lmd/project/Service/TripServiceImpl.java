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

   /* @Async
    public Trip createTrip(Trip trip) {
        trip.setStatus(TripStatus.PENDING);
        Trip saved = tripRepository.save(trip);

        // assign driver
        List<Driver> available = driverService.findAvailableDrivers();
        if (available.isEmpty()) {
            throw new NoAvailableDriverException(saved.getId());
        }
        Driver driver = available.get(0);
        driver.setStatus(com.example.delivery.entity.DriverStatus.BUSY);
        driverService.updateDriver(driver.getId(), driver);

        // link driver and persist
        saved.setDriver(driver);
        tripRepository.save(saved);

        // generate tasks
        taskService.generateTasks(saved, driver);
        return saved;
    }*/

    public Trip getTrip(Long id) throws TripNotFoundException {
        return tripRepository.findById(id)
                .orElseThrow(() -> new TripNotFoundException("Trip", id));
    }

   /* public Page<Trip> listTrips(Pageable pageable) {
        return tripRepository.findAll(pageable);
    }*/

    @Transactional
    public Trip updateTrip(Long id, Trip updated) throws TripNotFoundException {
        Trip existing = getTrip(id);
        existing.setTimeSlot(updated.getTimeSlot());
        existing.setPickupAddress(updated.getPickupAddress());
        // optionally reassign driver or regenerate stops/tasks here
        return existing;
    }

    public Trip createTrip(Trip trip) throws InvalidTripDataException, DriverNotFoundException {
        if (trip.getTimeSlot() == null || trip.getPickupAddress() == null) {
            throw new InvalidTripDataException("Trip must have a time slot and pickup address");
        }
        trip.setTripStatus(TripStatus.PENDING);
        Trip saved = tripRepository.save(trip);

        // assign driver
        List<Driver> available = driverService.findAvailableDrivers();
        if (available.isEmpty()) {
            throw new InvalidTripDataException("No available drivers for this trip");
        }
        Driver driver = available.get(0);
        driver.setStatus(DriverStatus.BUSY);
        driverService.updateDriver(driver.getId(), driver);

        // link driver and persist
        saved.setDriver(driver);
        tripRepository.save(saved);

        // generate tasks
        taskService.generateTasks(saved, driver);
        return saved;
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
