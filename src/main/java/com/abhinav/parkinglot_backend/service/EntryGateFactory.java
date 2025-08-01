package com.abhinav.parkinglot_backend.service;

import com.abhinav.parkinglot_backend.component.ParkingLot;
import com.abhinav.parkinglot_backend.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EntryGateFactory {

    @Autowired
    private ParkingLot parkingLot;

    public EntryGate createEntryGate(Vehicle vehicle) {
        return new EntryGate(vehicle, this.parkingLot.getParkingSlotList());
    }

}
