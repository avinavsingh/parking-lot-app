package com.abhinav.parkinglot_backend.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ticket {
    private String entryTime;
    private int id;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
}
