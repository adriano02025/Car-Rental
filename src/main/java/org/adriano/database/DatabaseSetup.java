package org.adriano.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    
    public static void createTables() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            String createClerksTable = "CREATE TABLE IF NOT EXISTS clerks (" +
                    "id SERIAL PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "surname VARCHAR(100) NOT NULL, " +
                    "gender VARCHAR(20), " +
                    "email VARCHAR(100) UNIQUE, " +
                    "phone VARCHAR(20), " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password VARCHAR(255) NOT NULL)";
            
            String createCustomersTable = "CREATE TABLE IF NOT EXISTS customers (" +
                    "id SERIAL PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "surname VARCHAR(100) NOT NULL, " +
                    "gender VARCHAR(20), " +
                    "email VARCHAR(100) UNIQUE, " +
                    "phone VARCHAR(20), " +
                    "address VARCHAR(255), " +
                    "password VARCHAR(255))";
            
            String createCarsTable = "CREATE TABLE IF NOT EXISTS cars (" +
                    "id SERIAL PRIMARY KEY, " +
                    "model VARCHAR(100) NOT NULL, " +
                    "manufacturer VARCHAR(100) NOT NULL, " +
                    "category VARCHAR(50), " +
                    "mileage INTEGER, " +
                    "daily_rate DECIMAL(10,2) NOT NULL, " +
                    "engine_size DECIMAL(6,2), " +
                    "available BOOLEAN DEFAULT true)";
            
            String createBookingsTable = "CREATE TABLE IF NOT EXISTS bookings (" +
                    "id SERIAL PRIMARY KEY, " +
                    "customer_id INTEGER REFERENCES customers(id), " +
                    "car_id INTEGER REFERENCES cars(id), " +
                    "start_date DATE NOT NULL, " +
                    "end_date DATE NOT NULL, " +
                    "total_cost DECIMAL(10,2), " +
                    "status VARCHAR(50) DEFAULT 'ACTIVE', " +
                    "clerk_id INTEGER REFERENCES clerks(id))";
            
            String createInvoicesTable = "CREATE TABLE IF NOT EXISTS invoices (" +
                    "id SERIAL PRIMARY KEY, " +
                    "booking_id INTEGER REFERENCES bookings(id), " +
                    "subtotal DECIMAL(10,2) NOT NULL, " +
                    "vat DECIMAL(10,2) NOT NULL, " +
                    "total DECIMAL(10,2) NOT NULL, " +
                    "issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
            
            stmt.execute(createClerksTable);
            stmt.execute(createCustomersTable);
            stmt.execute(createCarsTable);
            stmt.execute(createBookingsTable);
            stmt.execute(createInvoicesTable);
            
            System.out.println("All tables created successfully.");
            
            insertDefaultClerk(conn);
            
        } catch (SQLException e) {
            System.err.println("Error creating tables: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void insertDefaultClerk(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            String checkClerk = "SELECT COUNT(*) FROM clerks WHERE username = 'admin'";
            var rs = stmt.executeQuery(checkClerk);
            rs.next();
            if (rs.getInt(1) == 0) {
                String insertClerk = "INSERT INTO clerks (name, surname, gender, email, phone, username, password) " +
                        "VALUES ('Admin', 'User', 'Other', 'admin@carrental.com', '1234567890', 'admin', 'admin123')";
                stmt.execute(insertClerk);
                System.out.println("Default clerk created (username: admin, password: admin123)");
            }
        } catch (SQLException e) {
            System.err.println("Error inserting default clerk: " + e.getMessage());
        }
    }
}
