package com.parkinglot.dao;

import com.parkinglot.db.DBConnection;
import com.parkinglot.model.Ticket;

import java.sql.*;

public class TicketDAO {

    private Connection connection;

    public TicketDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    // Ticket insert karo — vehicle entry pe
    public int insertTicket(Ticket ticket) {
        String sql = "INSERT INTO tickets (license_plate, slot_id, entry_time, status) " +
                     "VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, ticket.getVehicle().getLicensePlate());
            ps.setString(2, ticket.getSlot().getSlotId());
            ps.setTimestamp(3, Timestamp.valueOf(ticket.getEntryTime()));
            ps.setString(4, "ACTIVE");

            ps.executeUpdate();

            // Auto generated ticket_id wapas lo
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error inserting ticket: " + e.getMessage());
        }
        return -1;
    }

    // Ticket close karo — vehicle exit pe
    public boolean closeTicket(int ticketId, Timestamp exitTime, double fee) {
        String sql = "UPDATE tickets SET exit_time = ?, total_fee = ?, status = 'CLOSED' " +
                     "WHERE ticket_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setTimestamp(1, exitTime);
            ps.setDouble(2, fee);
            ps.setInt(3, ticketId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error closing ticket: " + e.getMessage());
            return false;
        }
    }

    // Transaction save karo
    public boolean insertTransaction(int ticketId, double amount) {
        String sql = "INSERT INTO transactions (ticket_id, amount) VALUES (?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, ticketId);
            ps.setDouble(2, amount);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error inserting transaction: " + e.getMessage());
            return false;
        }
    }

    // Active ticket check karo — already parked hai?
    public boolean hasActiveTicket(String licensePlate) {
        String sql = "SELECT COUNT(*) FROM tickets WHERE license_plate = ? AND status = 'ACTIVE'";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, licensePlate);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error checking active ticket: " + e.getMessage());
        }
        return false;
    }
}