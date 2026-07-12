package com.parkinglot.report;

import com.parkinglot.db.DBConnection;

import java.sql.*;

public class SlotReport implements Reportable {

    private Connection connection;

    public SlotReport() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    @Override
    public void generateReport() {
        System.out.println("\n========== SLOT REPORT ==========");
        System.out.println("----------------------------------");

        slotsByLevel();
        occupancyRate();

        System.out.println("==================================\n");
    }

    private void slotsByLevel() {
        String sql = "SELECT level_number, slot_type, " +
                     "COUNT(*) as total, " +
                     "SUM(CASE WHEN is_occupied = TRUE THEN 1 ELSE 0 END) as occupied " +
                     "FROM parking_slots " +
                     "GROUP BY level_number, slot_type " +
                     "ORDER BY level_number, slot_type";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("Level | Type   | Total | Occupied | Free");
            System.out.println("------|--------|-------|----------|-----");

            while (rs.next()) {
                int level    = rs.getInt("level_number");
                String type  = rs.getString("slot_type");
                int total    = rs.getInt("total");
                int occupied = rs.getInt("occupied");
                int free     = total - occupied;

                System.out.printf("  %d   | %-6s |   %d   |    %d     |  %d%n",
                        level, type, total, occupied, free);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private void occupancyRate() {
        String sql = "SELECT " +
                     "COUNT(*) as total, " +
                     "SUM(CASE WHEN is_occupied = TRUE THEN 1 ELSE 0 END) as occupied " +
                     "FROM parking_slots";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total    = rs.getInt("total");
                int occupied = rs.getInt("occupied");
                double rate  = ((double) occupied / total) * 100;

                System.out.println("\nOverall Occupancy Rate: " +
                        String.format("%.1f", rate) + "%");
                System.out.println("Total Slots   : " + total);
                System.out.println("Occupied      : " + occupied);
                System.out.println("Free          : " + (total - occupied));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}