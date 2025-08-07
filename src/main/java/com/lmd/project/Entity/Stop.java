package com.lmd.project.Entity;

import com.lmd.project.Enums.StopType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;
    private String items;

    @Enumerated(EnumType.STRING)
    private StopType type;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;

}
