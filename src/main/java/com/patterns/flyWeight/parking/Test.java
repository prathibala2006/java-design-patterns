package com.patterns.flyWeight.parking;

import java.awt.*;

public class Test {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot();

        // Adding vehicles
        parkingLot.addVehicle(
                "Car", "Toyota", "Innova",
                "White", "TN01AB1234", 10
        );

        parkingLot.addVehicle(
                "Car", "Toyota", "Innova",
                "White", "TN02CD5678", 20
        );

        parkingLot.addVehicle(
                "Bike", "Honda", "Activa",
                "Black", "TN03EF9876", 30
        );

        parkingLot.displayVehicles();

        System.out.println(parkingLot.getUniqueVehicleTypeCount());
    }
}
