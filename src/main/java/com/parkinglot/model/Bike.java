package com.parkinglot.model;

public class Bike extends Vehicle {

    public Bike(String licensePlate, String ownerName) {
        super(licensePlate, ownerName, VehicleType.BIKE);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BIKE;
    }
}