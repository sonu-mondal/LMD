package com.lmd.project.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.lmd.project.Enums.TaskStatus;
import com.lmd.project.Enums.TripStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tripId;

    private String timeSlot;
    private String pickupAddress;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL)
    private List<Stop> stops = new ArrayList<>();

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL)
    private List<Task> tasks = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private TripStatus tripStatus;


}
