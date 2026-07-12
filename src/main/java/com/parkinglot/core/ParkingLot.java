package com.parkinglot.core;

import com.parkinglot.dao.SlotDAO;
import com.parkinglot.dao.TicketDAO;
import com.parkinglot.dao.VehicleDAO;
import com.parkinglot.model.*;
import com.parkinglot.strategy.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    // Singleton instance
    private static ParkingLot instance = null;

    // Data structures
    private List<ParkingLevel> levels;
    private Map<String, Ticket> activeTickets;      // licensePlate → Ticket
    private Map<VehicleType, PricingStrategy> pricingMap; // type → pricing

    // DAOs
    private VehicleDAO vehicleDAO;
    private SlotDAO slotDAO;
    private TicketDAO ticketDAO;

    // Private constructor
    private ParkingLot() {
        levels        = new ArrayList<>();
        activeTickets = new HashMap<>();
        pricingMap    = new HashMap<>();

        vehicleDAO = new VehicleDAO();
        slotDAO    = new SlotDAO();
        ticketDAO  = new TicketDAO();

        initializePricing();
        initializeLevels();
    }

    // Singleton getInstance
    public static ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    // Pricing map setup
    private void initializePricing() {
        pricingMap.put(VehicleType.BIKE,  new BikePricing());
        pricingMap.put(VehicleType.CAR,   new CarPricing());
        pricingMap.put(VehicleType.TRUCK, new TruckPricing());
    }

    // DB se slots load karke levels mein daalo
    private void initializeLevels() {
        // Teen levels banao
        for (int i = 1; i <= 3; i++) {
            levels.add(new ParkingLevel(i));
        }

        // DB se saare slots load karo
        List<ParkingSlot> allSlots = slotDAO.getAllSlots();
        for (ParkingSlot slot : allSlots) {
            int levelNum = slot.getLevelNumber();
            levels.get(levelNum - 1).addSlot(slot);
        }

        System.out.println("✅ Parking lot initialized with " + allSlots.size() + " slots!");
    }

    // =====================
    // PARK VEHICLE
    // =====================
    public Ticket parkVehicle(Vehicle vehicle) {

        // Check 1: Already parked hai?
        if (activeTickets.containsKey(vehicle.getLicensePlate())) {
            System.out.println("⚠️ Vehicle already parked: " + vehicle.getLicensePlate());
            return null;
        }

        // Check 2: DB mein active ticket hai?
        if (ticketDAO.hasActiveTicket(vehicle.getLicensePlate())) {
            System.out.println("⚠️ Vehicle already has active ticket: " + vehicle.getLicensePlate());
            return null;
        }

        // Slot dhundho — Level 1 se pehle, phir 2, phir 3
        ParkingSlot availableSlot = null;
        ParkingLevel assignedLevel = null;

        for (ParkingLevel level : levels) {
            ParkingSlot slot = level.getAvailableSlot(vehicle.getVehicleType());
            if (slot != null) {
                availableSlot  = slot;
                assignedLevel  = level;
                break;
            }
        }

        // Koi slot nahi mila
        if (availableSlot == null) {
            System.out.println("⚠️ No slots available for: " + vehicle.getVehicleType());
            // Waiting queue mein daalo — Level 1 mein
            levels.get(0).addToWaiting(vehicle, vehicle.getVehicleType());
            System.out.println("🕐 Added to waiting queue: " + vehicle.getLicensePlate());
            return null;
        }

        // Slot mil gaya — park karo
        availableSlot.parkVehicle(vehicle);

        // Ticket banao
        Ticket ticket = new Ticket(vehicle, availableSlot);

        // DB mein save karo
        vehicleDAO.insertVehicle(vehicle);
        slotDAO.markOccupied(availableSlot.getSlotId());
        int ticketId = ticketDAO.insertTicket(ticket);
        ticket.setTicketId(ticketId);

        // HashMap mein daalo — O(1) exit ke liye
        activeTickets.put(vehicle.getLicensePlate(), ticket);

        System.out.println("✅ Vehicle parked successfully!");
        System.out.println(ticket);

        return ticket;
    }

    // =====================
    // EXIT VEHICLE
    // =====================
    public double exitVehicle(String licensePlate) {

        // O(1) lookup — HashMap se
        Ticket ticket = activeTickets.get(licensePlate);

        if (ticket == null) {
            System.out.println("❌ No active ticket found for: " + licensePlate);
            return -1;
        }

        // Hours calculate karo
        long hours = ticket.getParkedHours();

        // Strategy pattern — pricing
        VehicleType type = ticket.getVehicle().getVehicleType();
        PricingStrategy pricing = pricingMap.get(type);
        double fee = pricing.calculateFee(hours);

        // Ticket close karo
        ticket.closeTicket(fee);

        // DB update karo
        Timestamp exitTime = Timestamp.valueOf(ticket.getExitTime());
        ticketDAO.closeTicket(ticket.getTicketId(), exitTime, fee);
        ticketDAO.insertTransaction(ticket.getTicketId(), fee);

        // Slot free karo
        ParkingSlot slot = ticket.getSlot();
        ParkingLevel level = levels.get(slot.getLevelNumber() - 1);
        level.returnSlot(slot);
        slotDAO.markFree(slot.getSlotId());

        // HashMap se remove karo
        activeTickets.remove(licensePlate);

        // Waiting queue check karo
        Vehicle waitingVehicle = level.getNextWaiting(type);
        if (waitingVehicle != null) {
            System.out.println("🔔 Slot available! Parking waiting vehicle: " 
                             + waitingVehicle.getLicensePlate());
            parkVehicle(waitingVehicle);
        }

        // Receipt print karo
        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Vehicle    : " + licensePlate);
        System.out.println("Hours      : " + hours);
        System.out.println("Total Fee  : Rs." + fee);
        System.out.println("Slot       : " + slot.getSlotId());
        System.out.println("==============================\n");

        return fee;
    }

    // =====================
    // AVAILABLE SLOTS
    // =====================
    public void displayAvailableSlots() {
        System.out.println("\n====== AVAILABLE SLOTS ======");
        for (ParkingLevel level : levels) {
            System.out.println("Level " + level.getLevelNumber() + ":");
            System.out.println("  Bikes  (SMALL)  : " + level.getAvailableCount(VehicleType.BIKE));
            System.out.println("  Cars   (MEDIUM) : " + level.getAvailableCount(VehicleType.CAR));
            System.out.println("  Trucks (LARGE)  : " + level.getAvailableCount(VehicleType.TRUCK));
        }
        System.out.println("==============================\n");
    }

    // =====================
    // ACTIVE TICKETS
    // =====================
    public void displayActiveTickets() {
        System.out.println("\n====== ACTIVE TICKETS ======");
        if (activeTickets.isEmpty()) {
            System.out.println("No active tickets!");
        } else {
            for (Ticket t : activeTickets.values()) {
                System.out.println(t);
            }
        }
        System.out.println("=============================\n");
    }

    public List<ParkingLevel> getLevels()              { return levels;        }
    public Map<String, Ticket> getActiveTickets()      { return activeTickets; }
}