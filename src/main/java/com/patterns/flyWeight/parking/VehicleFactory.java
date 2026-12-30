package com.patterns.flyWeight.parking;

import java.util.HashMap;
import java.util.Map;

public class VehicleFactory {
    Map<String,Vehicle> vehicles = new HashMap<>();

    public Vehicle getVehicle(String vehicleType, String brand , String model , String colour){
        String key =
                vehicleType+"-"+brand+"-"+model+"-"+colour;
        return vehicles.computeIfAbsent(key,K->
                new VehicleType(vehicleType,brand,model,colour)
                );
    }
    public int getVehicleTypeCount() {
        return vehicles.size();
    }

}
