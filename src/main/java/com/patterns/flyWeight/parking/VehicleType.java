package com.patterns.flyWeight.parking;

public class VehicleType implements Vehicle {
    private final  String vehicleType ;
    private final String brand ;
    private final String model;
    private final String colour;

    public VehicleType(String vehicleType, String brand, String model, String colour) {
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.model = model;
        this.colour = colour;
    }

    @Override
    public void display(String vehicleNumber, int parkingSlot) {
        System.out.println("Vehicle Type :" + vehicleType);
        System.out.println("Brand :" + brand);
        System.out.println("Model :" + model);
        System.out.println("colour :" +colour);
        System.out.println("vehicleNumber :" +vehicleNumber);
        System.out.println("parking Slot :" +parkingSlot);
    }
}
