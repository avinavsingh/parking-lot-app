package com.abhinav.parkinglot_backend.service;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import com.abhinav.parkinglot_backend.model.ParkingSlot;
import com.abhinav.parkinglot_backend.model.Ticket;
import com.abhinav.parkinglot_backend.util.ParkingSlotStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingSlotManager {
    private final List<List<ParkingSlot>> parkingSlotList;

    @Autowired
    private ParkingSlotStrategy parkingSlotStrategy;

    public ParkingSlotManager(List<List<ParkingSlot>> parkingSlotList, ParkingSlotStrategy parkingSlotStrategy) {
        this.parkingSlotList = parkingSlotList;
        this.parkingSlotStrategy = parkingSlotStrategy;
    }

    public ParkingSlot findParkingSlot(VehicleType vehicleType) {
        return this.parkingSlotStrategy.findParkingSlot(parkingSlotList,vehicleType);
    }

    public void reserveParkingSlot(Ticket ticket) {
        ticket.getParkingSlot().setEmpty(false);
        ticket.getParkingSlot().setVehicle(ticket.getVehicle());
    }

    public void freeParkingSlot(Ticket ticket) {
        ticket.getParkingSlot().setEmpty(true);
        ticket.getParkingSlot().setVehicle(null);
    }
}