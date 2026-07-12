package com.parkinglot.main;

import com.parkinglot.core.ParkingLot;
import com.parkinglot.factory.VehicleFactory;
import com.parkinglot.model.Vehicle;
import com.parkinglot.report.DailyReport;
import com.parkinglot.report.Reportable;
import com.parkinglot.report.SlotReport;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   SMART PARKING MANAGEMENT SYSTEM     ");
        System.out.println("========================================");

        // ParkingLot initialize karo
        ParkingLot parkingLot = ParkingLot.getInstance();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();

            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    handleParkVehicle(scanner, parkingLot);
                    break;

                case "2":
                    handleExitVehicle(scanner, parkingLot);
                    break;

                case "3":
                    parkingLot.displayAvailableSlots();
                    break;

                case "4":
                    parkingLot.displayActiveTickets();
                    break;

                case "5":
                    Reportable daily = new DailyReport();
                    daily.generateReport();
                    break;

                case "6":
                    Reportable slot = new SlotReport();
                    slot.generateReport();
                    break;

                case "7":
                    running = false;
                    System.out.println("Goodbye! Thank you for using Smart Parking System.");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Please enter 1-7.");
            }
        }

        scanner.close();
    }

    // =====================
    // MENU PRINT
    // =====================
    private static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("           MAIN MENU                    ");
        System.out.println("----------------------------------------");
        System.out.println("1. Park Vehicle");
        System.out.println("2. Exit Vehicle");
        System.out.println("3. View Available Slots");
        System.out.println("4. View Active Tickets");
        System.out.println("5. Daily Report");
        System.out.println("6. Slot Report");
        System.out.println("7. Exit System");
        System.out.println("----------------------------------------");
    }

    // =====================
    // PARK VEHICLE
    // =====================
    private static void handleParkVehicle(Scanner scanner, ParkingLot parkingLot) {
        System.out.println("\n--- PARK VEHICLE ---");

        System.out.print("Enter License Plate (e.g. MH12AB1234): ");
        String licensePlate = scanner.nextLine().trim().toUpperCase();

        if (licensePlate.isEmpty()) {
            System.out.println("❌ License plate cannot be empty!");
            return;
        }

        System.out.println("Vehicle Type:");
        System.out.println("  1. BIKE");
        System.out.println("  2. CAR");
        System.out.println("  3. TRUCK");
        System.out.print("Enter choice (1/2/3): ");
        String typeChoice = scanner.nextLine().trim();

        String vehicleType;
        switch (typeChoice) {
            case "1": vehicleType = "BIKE";  break;
            case "2": vehicleType = "CAR";   break;
            case "3": vehicleType = "TRUCK"; break;
            default:
                System.out.println("❌ Invalid vehicle type!");
                return;
        }

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine().trim();

        if (ownerName.isEmpty()) {
            System.out.println("❌ Owner name cannot be empty!");
            return;
        }

        try {
            Vehicle vehicle = VehicleFactory.createVehicle(vehicleType, licensePlate, ownerName);
            parkingLot.parkVehicle(vehicle);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // =====================
    // EXIT VEHICLE
    // =====================
    private static void handleExitVehicle(Scanner scanner, ParkingLot parkingLot) {
        System.out.println("\n--- EXIT VEHICLE ---");

        System.out.print("Enter License Plate: ");
        String licensePlate = scanner.nextLine().trim().toUpperCase();

        if (licensePlate.isEmpty()) {
            System.out.println("❌ License plate cannot be empty!");
            return;
        }

        parkingLot.exitVehicle(licensePlate);
    }
}