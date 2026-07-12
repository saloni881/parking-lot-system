package com.parkinglot.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {

    private int ticketId;
    private Vehicle vehicle;
    private ParkingSlot slot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double totalFee;
    private String status;

    // Entry pe banata hai
    public Ticket(Vehicle vehicle, ParkingSlot slot) {
        this.vehicle   = vehicle;
        this.slot      = slot;
        this.entryTime = LocalDateTime.now();
        this.exitTime  = null;
        this.totalFee  = 0.0;
        this.status    = "ACTIVE";
    }

    // DB se load karne ke liye
    public Ticket(int ticketId, Vehicle vehicle, ParkingSlot slot,
                  LocalDateTime entryTime) {
        this.ticketId  = ticketId;
        this.vehicle   = vehicle;
        this.slot      = slot;
        this.entryTime = entryTime;
        this.status    = "ACTIVE";
    }

    public void closeTicket(double fee) {
        this.exitTime = LocalDateTime.now();
        this.totalFee = fee;
        this.status   = "CLOSED";
    }

    public long getParkedHours() {
        LocalDateTime exit = (exitTime != null) ? exitTime : LocalDateTime.now();
        return java.time.Duration.between(entryTime, exit).toHours() + 1;
    }

    public int           getTicketId()  { return ticketId;  }
    public Vehicle       getVehicle()   { return vehicle;   }
    public ParkingSlot   getSlot()      { return slot;      }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime()  { return exitTime;  }
    public double        getTotalFee()  { return totalFee;  }
    public String        getStatus()    { return status;    }
    public void          setTicketId(int id) { this.ticketId = id; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "\n========== TICKET ==========\n" +
               "Ticket ID  : " + ticketId                + "\n" +
               "Vehicle    : " + vehicle.getLicensePlate() + "\n" +
               "Owner      : " + vehicle.getOwnerName()    + "\n" +
               "Slot       : " + slot.getSlotId()          + "\n" +
               "Entry Time : " + entryTime.format(fmt)     + "\n" +
               "Status     : " + status                    + "\n" +
               "============================\n";
    }
}