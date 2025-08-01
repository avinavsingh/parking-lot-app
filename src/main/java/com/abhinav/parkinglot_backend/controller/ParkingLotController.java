package com.abhinav.parkinglot_backend.controller;

import com.abhinav.parkinglot_backend.component.ParkingLot;
import com.abhinav.parkinglot_backend.model.Ticket;
import com.abhinav.parkinglot_backend.model.Vehicle;
import com.abhinav.parkinglot_backend.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1")
public class ParkingLotController {

    @Autowired
    private ParkingLot parkingLot;

    @Autowired
    private EntryGateFactory entryGateFactory;

    @Autowired
    private ExitGateFactory exitGateFactory;

    @GetMapping(path="/parkingLotStatus")
    public ResponseEntity<ParkingLot> parkingLotStatus() {
        return ResponseEntity.ok(parkingLot);
    }

    @PostMapping(path="/enter-vehicle")
    public ResponseEntity<Ticket> enterVehicle(@RequestBody Vehicle vehicle) {
        EntryGate entryGate = entryGateFactory.createEntryGate(vehicle);
        Ticket ticket = entryGate.generateTicket();
        if(ticket == null) return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(null);
        return  ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @PostMapping(path="/exit-vehicle")
    public ResponseEntity<String> exitVehicle(@RequestBody Ticket ticket) {
        ExitGate exitGate = exitGateFactory.createExitGate(ticket);
        String cost = exitGate.costCalculation().toString();
        exitGate.freeUpParkingSlot();
        return ResponseEntity.ok("Rs. " + cost);
    }
}
