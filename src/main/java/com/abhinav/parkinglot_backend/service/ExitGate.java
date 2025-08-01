package com.abhinav.parkinglot_backend.service;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import com.abhinav.parkinglot_backend.model.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class ExitGate {
    private Ticket ticket;
    private Double costing;
    private ParkingSlotManager parkingSlotManager;

    public ExitGate(Ticket ticket, ParkingSlotManager parkingSlotManager) {
        this.ticket = ticket;
        this.parkingSlotManager = parkingSlotManager;
    }

    public Double costCalculation() {
        if(ticket.getVehicle().getType() == VehicleType.FOUR_WHEELER) {
            this.costing = 1.0;
        } else {
            this.costing = 0.5;
        }
        String fixedEntryTime = this.ticket.getEntryTime().replace("IST", "Asia/Kolkata");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(fixedEntryTime, formatter);
        Date entryDate = Date.from(zonedDateTime.toInstant());
        Date nowDate = Date.from(Instant.now());
        long millisDiff = nowDate.getTime() - entryDate.getTime();
        return millisDiff * this.costing;
    }

    public void freeUpParkingSlot() {
        this.parkingSlotManager.freeParkingSlot(this.ticket);
    }
}
