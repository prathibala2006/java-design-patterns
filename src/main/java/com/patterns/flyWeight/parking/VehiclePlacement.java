package com.patterns.flyWeight.parking;

import java.time.LocalDateTime;

public class VehiclePlacement {

    private final Vehicle vehicle;
    private final String vehicleNumber;
    private final int parkingSlot;
    private final LocalDateTime entryTime;


    public VehiclePlacement(Vehicle vehicle, String vehicleNumber, int parkingSlot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.vehicleNumber = vehicleNumber;
        this.parkingSlot = parkingSlot;
        this.entryTime = entryTime;
    }

    public void display(){
        vehicle.display(vehicleNumber,parkingSlot);
        System.out.println("Entry Time : " + entryTime);
    }
}
