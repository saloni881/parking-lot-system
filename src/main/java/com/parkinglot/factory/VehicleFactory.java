package com.parkinglot.factory;

import com.parkinglot.model.Bike;
import com.parkinglot.model.Car;
import com.parkinglot.model.Truck;
import com.parkinglot.model.Vehicle;

public class VehicleFactory {

    public static Vehicle createVehicle(String type,
                                        String licensePlate,
                                        String ownerName) {
        if (type == null) {
            throw new IllegalArgumentException("Vehicle type null nahi ho sakta");
        }

        switch (type.toUpperCase()) {
            case "CAR":   return new Car(licensePlate, ownerName);
            case "BIKE":  return new Bike(licensePlate, ownerName);
            case "TRUCK": return new Truck(licensePlate, ownerName);
            default:
                throw new IllegalArgumentException("Invalid vehicle type: " + type);
        }
    }
}