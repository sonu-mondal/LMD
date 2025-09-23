package com.lmd.project.DTO;

import com.lmd.project.Entity.Driver;
import com.lmd.project.Entity.Trip;
import com.lmd.project.Enums.DriverStatus;
import com.lmd.project.Enums.TaskStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Builder
public class TaskDTO {

    private Long taskId;

    @NotBlank
    private String description;

    @NotNull
    private TaskStatus status;

    private Trip trip;
    private Driver driver;

}
