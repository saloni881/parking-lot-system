package com.parkinglot.report;

import com.parkinglot.db.DBConnection;

import java.sql.*;

public class DailyReport implements Reportable {

    private Connection connection;

    public DailyReport() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    @Override
    public void generateReport() {
        System.out.println("\n========== DAILY REPORT ==========");
        System.out.println("Date: " + java.time.LocalDate.now());
        System.out.println("-----------------------------------");

        totalVehiclesToday();
        totalRevenueToday();
        vehicleTypeBreakdown();

        System.out.println("===================================\n");
    }

    private void totalVehiclesToday() {
        String sql = "SELECT COUNT(*) FROM tickets " +
                     "WHERE DATE(entry_time) = CURDATE()";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Total Vehicles Today : " + rs.getInt(1));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void totalRevenueToday() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM transactions " +
                     "WHERE DATE(payment_time) = CURDATE()";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Total Revenue Today  : Rs." + rs.getDouble(1));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void vehicleTypeBreakdown() {
        String sql = "SELECT v.vehicle_type, COUNT(*) as count " +
                     "FROM tickets t " +
                     "JOIN vehicles v ON t.license_plate = v.license_plate " +
                     "WHERE DATE(t.entry_time) = CURDATE() " +
                     "GROUP BY v.vehicle_type";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("Vehicle Type Breakdown:");
            while (rs.next()) {
                System.out.println("  " + rs.getString("vehicle_type") +
                                   " : " + rs.getInt("count"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}