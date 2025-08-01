package com.abhinav.parkinglot_backend.model;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Vehicle {
    private int id;
    private VehicleType type;
}
