package com.parkinglot.dao;

import com.parkinglot.db.DBConnection;
import com.parkinglot.model.ParkingSlot;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SlotDAO {

    private Connection connection;

    public SlotDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    // Slot occupied mark karo
    public boolean markOccupied(String slotId) {
        String sql = "UPDATE parking_slots SET is_occupied = TRUE WHERE slot_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, slotId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error marking slot occupied: " + e.getMessage());
            return false;
        }
    }

    // Slot free karo
    public boolean markFree(String slotId) {
        String sql = "UPDATE parking_slots SET is_occupied = FALSE WHERE slot_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, slotId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error marking slot free: " + e.getMessage());
            return false;
        }
    }

    // Saare slots load karo DB se — startup pe use hoga
    public List<ParkingSlot> getAllSlots() {
        List<ParkingSlot> slots = new ArrayList<>();
        String sql = "SELECT * FROM parking_slots ORDER BY slot_id";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String slotId      = rs.getString("slot_id");
                int levelNumber    = rs.getInt("level_number");
                String slotType    = rs.getString("slot_type");
                boolean isOccupied = rs.getBoolean("is_occupied");

                ParkingSlot slot = new ParkingSlot(slotId, levelNumber, slotType);
                slots.add(slot);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error loading slots: " + e.getMessage());
        }
        return slots;
    }

    // Available slots count by type
    public int getAvailableCount(String slotType) {
        String sql = "SELECT COUNT(*) FROM parking_slots WHERE slot_type = ? AND is_occupied = FALSE";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, slotType);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error counting slots: " + e.getMessage());
        }
        return 0;
    }
}