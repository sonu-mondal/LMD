package com.lmd.project.DTO;


import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Stop;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TripDTO {

    private Long tripId;

    @NotBlank
    private String timeSlot;

    @NotBlank
    private String pickupAddress;

    @NotNull
    private Long driverId;

    @Valid
    private List<StopDTO> stops;

    @Valid
    private List<TaskDTO> tasks;





}
