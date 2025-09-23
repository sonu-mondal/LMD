package com.lmd.project.DTO;

import com.lmd.project.Entity.Trip;
import com.lmd.project.Enums.StopType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class StopDTO {

    private Long stopId;

    @NotBlank
    private String address;

    @NotBlank
    private String items;

    @NotNull
    private StopType type;

    private Trip trip;
}
