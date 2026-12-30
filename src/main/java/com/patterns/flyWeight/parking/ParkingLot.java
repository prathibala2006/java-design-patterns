package com.patterns.flyWeight.parking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private final VehicleFactory factory = new VehicleFactory();
    private final List<VehiclePlacement> vehicles = new ArrayList<>();

    public void addVehicle(String vehicleType, String brand ,
                           String model, String color, String vehicleNumber,int parkingSlot){
        Vehicle vehicle = factory.getVehicle(vehicleType,brand,model,color);

        VehiclePlacement placement = new VehiclePlacement(vehicle,vehicleNumber,parkingSlot, LocalDateTime.now());

        vehicles.add(placement);
    }

    public void displayVehicles(){
        for(VehiclePlacement vehiclePlacement : vehicles){
            vehiclePlacement.display();
            System.out.println();
        }
    }

    public int getUniqueVehicleTypeCount() {
        return factory.getVehicleTypeCount();
    }

}
