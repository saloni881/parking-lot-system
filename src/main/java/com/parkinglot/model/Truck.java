package com.parkinglot.model;

public class Truck extends Vehicle {

    public Truck(String licensePlate, String ownerName) {
        super(licensePlate, ownerName, VehicleType.TRUCK);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TRUCK;
    }
}