package com.abhinav.parkinglot_backend.service;

import com.abhinav.parkinglot_backend.model.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExitGateFactory {
    @Autowired
    private ParkingSlotManager parkingSlotManager;

    public ExitGate createExitGate(Ticket ticket) {
        return new ExitGate(ticket, this.parkingSlotManager);
    }
}
