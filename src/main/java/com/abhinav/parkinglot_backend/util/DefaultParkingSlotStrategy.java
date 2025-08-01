package com.abhinav.parkinglot_backend.util;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import com.abhinav.parkinglot_backend.model.ParkingSlot;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DefaultParkingSlotStrategy  implements  ParkingSlotStrategy{

    @Override
    public ParkingSlot findParkingSlot(List<List<ParkingSlot>> parkingSlotList, VehicleType vehicleType) {
        for (List<ParkingSlot> row : parkingSlotList) {
            for (ParkingSlot slot : row) {
                if (slot.isEmpty() && slot.getType() == vehicleType) {
                    return slot;
                }
            }
        }
        return null;
    }
}