package com.lmd.project.Repository;

import com.lmd.project.Entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    // Additional query methods can be defined here if needed
    //find all trips assigned to a particular driver
  //  List<Trip> findByDriverId(Long driverId);

}
