package com.parkinglot.model;

public class Car extends Vehicle {

    public Car(String licensePlate, String ownerName) {
        super(licensePlate, ownerName, VehicleType.CAR);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }
}