package com.lmd.project.Entity;

import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Enums.VehicleStatus;
import com.lmd.project.Enums.VehicleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    private int capacity;

    @Enumerated(EnumType.STRING)
    private VehicleStatus status;

    @OneToOne(mappedBy = "vehicle", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Driver driver;

}
