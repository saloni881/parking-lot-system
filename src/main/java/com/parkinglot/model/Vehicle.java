package com.parkinglot.model;

public abstract class Vehicle {

    private String licensePlate;
    private String ownerName;
    private VehicleType vehicleType;

    public Vehicle(String licensePlate, String ownerName, VehicleType vehicleType) {
        this.licensePlate = licensePlate;
        this.ownerName    = ownerName;
        this.vehicleType  = vehicleType;
    }

    public abstract VehicleType getVehicleType();

    public String getLicensePlate() { return licensePlate; }
    public String getOwnerName()    { return ownerName;    }

    @Override
    public String toString() {
        return "Vehicle[" + vehicleType + " | " + licensePlate + " | " + ownerName + "]";
    }
}