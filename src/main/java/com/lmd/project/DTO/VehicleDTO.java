package com.lmd.project.DTO;

import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Enums.VehicleStatus;
import com.lmd.project.Enums.VehicleType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder
public class VehicleDTO {

    private Long vehicleId;

    @NotNull
    private VehicleType type;

    @Min(1)
    private int capacity;

    @NotNull
    private VehicleStatus status;



}
