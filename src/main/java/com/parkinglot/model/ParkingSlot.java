package com.parkinglot.model;

public class ParkingSlot implements Comparable<ParkingSlot> {

    private String slotId;
    private int levelNumber;
    private String slotType;
    private boolean isOccupied;
    private Vehicle currentVehicle;

    public ParkingSlot(String slotId, int levelNumber, String slotType) {
        this.slotId         = slotId;
        this.levelNumber    = levelNumber;
        this.slotType       = slotType;
        this.isOccupied     = false;
        this.currentVehicle = null;
    }

    @Override
    public int compareTo(ParkingSlot other) {
        return this.slotId.compareTo(other.slotId);
    }

    public void parkVehicle(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.isOccupied     = true;
    }

    public void removeVehicle() {
        this.currentVehicle = null;
        this.isOccupied     = false;
    }

    public String  getSlotId()          { return slotId;         }
    public int     getLevelNumber()     { return levelNumber;    }
    public String  getSlotType()        { return slotType;       }
    public boolean isOccupied()         { return isOccupied;     }
    public Vehicle getCurrentVehicle()  { return currentVehicle; }

    @Override
    public String toString() {
        return "Slot[" + slotId + " | " + slotType + " | " +
               (isOccupied ? "OCCUPIED" : "FREE") + "]";
    }
}