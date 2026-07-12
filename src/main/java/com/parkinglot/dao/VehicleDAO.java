package com.parkinglot.dao;

import com.parkinglot.db.DBConnection;
import com.parkinglot.factory.VehicleFactory;
import com.parkinglot.model.Vehicle;

import java.sql.*;

public class VehicleDAO {

    private Connection connection;

    public VehicleDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    // Vehicle insert karo DB mein
    public boolean insertVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (license_plate, vehicle_type, owner_name) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, vehicle.getLicensePlate());
            ps.setString(2, vehicle.getVehicleType().toString());
            ps.setString(3, vehicle.getOwnerName());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("⚠️ Vehicle already exists: " + vehicle.getLicensePlate());
            return false;
        } catch (SQLException e) {
            System.out.println("❌ Error inserting vehicle: " + e.getMessage());
            return false;
        }
    }

    // License plate se vehicle dhundho
    public Vehicle findByLicensePlate(String licensePlate) {
        String sql = "SELECT * FROM vehicles WHERE license_plate = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, licensePlate);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String type      = rs.getString("vehicle_type");
                String ownerName = rs.getString("owner_name");
                return VehicleFactory.createVehicle(type, licensePlate, ownerName);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error finding vehicle: " + e.getMessage());
        }
        return null;
    }

    // Vehicle exist karta hai?
    public boolean exists(String licensePlate) {
        String sql = "SELECT COUNT(*) FROM vehicles WHERE license_plate = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, licensePlate);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error checking vehicle: " + e.getMessage());
        }
        return false;
    }
}