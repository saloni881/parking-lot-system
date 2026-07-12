package com.parkinglot.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection instance = null;
    private Connection connection = null;

    private static final String URL      = "jdbc:mysql://localhost:3306/parking_lot_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "02062005"; // apna password daalo

    private DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Database connected successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
    }

// getInstance() method update karo
public static DBConnection getInstance() {
    if (instance == null) {
        instance = new DBConnection();
    }
    // Connection closed ho gayi? Reconnect karo
    try {
        if (instance.connection == null || instance.connection.isClosed()) {
            instance = new DBConnection();
        }
    } catch (SQLException e) {
        System.out.println("❌ Connection check failed: " + e.getMessage());
    }
    return instance;
}

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Database connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error closing connection: " + e.getMessage());
        }
    }
}