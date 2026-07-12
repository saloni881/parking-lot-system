package com.parkinglot.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class ParkingLevel {

    private int levelNumber;
    private ArrayList<ParkingSlot> allSlots;

    private PriorityQueue<ParkingSlot> availableBikeSlots;
    private PriorityQueue<ParkingSlot> availableCarSlots;
    private PriorityQueue<ParkingSlot> availableTruckSlots;

    private Queue<Vehicle> bikeWaitingQueue;
    private Queue<Vehicle> carWaitingQueue;
    private Queue<Vehicle> truckWaitingQueue;

    public ParkingLevel(int levelNumber) {
        this.levelNumber         = levelNumber;
        this.allSlots            = new ArrayList<>();
        this.availableBikeSlots  = new PriorityQueue<>();
        this.availableCarSlots   = new PriorityQueue<>();
        this.availableTruckSlots = new PriorityQueue<>();
        this.bikeWaitingQueue    = new LinkedList<>();
        this.carWaitingQueue     = new LinkedList<>();
        this.truckWaitingQueue   = new LinkedList<>();
    }

    public void addSlot(ParkingSlot slot) {
        allSlots.add(slot);
        switch (slot.getSlotType()) {
            case "SMALL":  availableBikeSlots.add(slot);  break;
            case "MEDIUM": availableCarSlots.add(slot);   break;
            case "LARGE":  availableTruckSlots.add(slot); break;
        }
    }

    public ParkingSlot getAvailableSlot(VehicleType type) {
        switch (type) {
            case BIKE:  return availableBikeSlots.poll();
            case CAR:   return availableCarSlots.poll();
            case TRUCK: return availableTruckSlots.poll();
            default:    return null;
        }
    }

    public void returnSlot(ParkingSlot slot) {
        slot.removeVehicle();
        switch (slot.getSlotType()) {
            case "SMALL":  availableBikeSlots.add(slot);  break;
            case "MEDIUM": availableCarSlots.add(slot);   break;
            case "LARGE":  availableTruckSlots.add(slot); break;
        }
    }

    public int getAvailableCount(VehicleType type) {
        switch (type) {
            case BIKE:  return availableBikeSlots.size();
            case CAR:   return availableCarSlots.size();
            case TRUCK: return availableTruckSlots.size();
            default:    return 0;
        }
    }

    public void addToWaiting(Vehicle vehicle, VehicleType type) {
        switch (type) {
            case BIKE:  bikeWaitingQueue.add(vehicle);  break;
            case CAR:   carWaitingQueue.add(vehicle);   break;
            case TRUCK: truckWaitingQueue.add(vehicle); break;
        }
    }

    public Vehicle getNextWaiting(VehicleType type) {
        switch (type) {
            case BIKE:  return bikeWaitingQueue.poll();
            case CAR:   return carWaitingQueue.poll();
            case TRUCK: return truckWaitingQueue.poll();
            default:    return null;
        }
    }

    public int getLevelNumber()                { return levelNumber; }
    public ArrayList<ParkingSlot> getAllSlots() { return allSlots;   }
}