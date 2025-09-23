package com.lmd.project.DTO;

import com.lmd.project.Entity.Task;
import com.lmd.project.Entity.Trip;
import com.lmd.project.Entity.Vehicle;
import com.lmd.project.Enums.DriverStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder
public class DriverDTO {

    private Long driverId;

    @NotBlank
    private String name;

    @NotNull
    private DriverStatus status;

    @NotNull
    private Long vehicleId;
    private List<Trip> trips;
    private List<Task> tasks;
}
