package com.abhinav.parkinglot_backend.model;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ParkingSlot {

    private int id;
    private boolean isEmpty;
    private Vehicle vehicle;
    private VehicleType type;

}
