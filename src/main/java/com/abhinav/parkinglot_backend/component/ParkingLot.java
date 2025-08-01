package com.abhinav.parkinglot_backend.component;

import com.abhinav.parkinglot_backend.enums.VehicleType;
import com.abhinav.parkinglot_backend.model.ParkingSlot;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Getter
@Setter
public class ParkingLot {
    List<List<ParkingSlot>> parkingSlotList;

    public ParkingLot() {
        this.parkingSlotList = Arrays.asList(Arrays.asList(new ParkingSlot(1234, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1235, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1236, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1237, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1238, true,null,VehicleType.FOUR_WHEELER) ),
                Arrays.asList(new ParkingSlot(1239, true,null, VehicleType.FOUR_WHEELER),new ParkingSlot(1240, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1241, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1242, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1243, true,null,VehicleType.FOUR_WHEELER) ),
                Arrays.asList(new ParkingSlot(1244, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1245, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1246, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1247, true,null,VehicleType.FOUR_WHEELER),new ParkingSlot(1248, true,null,VehicleType.FOUR_WHEELER) ));

    }
}