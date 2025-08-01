package com.abhinav.parkinglot_backend.service;

import com.abhinav.parkinglot_backend.model.ParkingSlot;
import com.abhinav.parkinglot_backend.model.Ticket;
import com.abhinav.parkinglot_backend.model.Vehicle;
import com.abhinav.parkinglot_backend.util.DefaultParkingSlotStrategy;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;

public class EntryGate {
    ParkingSlotManager parkingSlotManager;
    private final Vehicle vehicle;
    static int ticketId = 123;

    public EntryGate(Vehicle vehicle, List<List<ParkingSlot>> parkingSlotList) {
        this.vehicle = vehicle;
        this.parkingSlotManager = new ParkingSlotManager(parkingSlotList,new DefaultParkingSlotStrategy());
    }

    public Ticket generateTicket() {
        ParkingSlot parkingSlot = this.parkingSlotManager.findParkingSlot(this.vehicle.getType());
        if(parkingSlot == null) return null;
        parkingSlot.setEmpty(false);
        parkingSlot.setVehicle(vehicle);
        Ticket ticket = new Ticket(Date.from(Instant.now()).toString(), ticketId, vehicle, parkingSlot);
        ticketId++;
        return ticket;
    }

}