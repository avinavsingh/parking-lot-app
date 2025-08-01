package com.abhinav.parkinglot_backend.util;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import com.abhinav.parkinglot_backend.model.ParkingSlot;

import java.util.List;

public interface ParkingSlotStrategy {

    ParkingSlot findParkingSlot(List<List<ParkingSlot>> parkingSlotList, VehicleType vehicleType);
}
