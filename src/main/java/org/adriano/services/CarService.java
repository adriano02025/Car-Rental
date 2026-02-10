package org.adriano.services;

import org.adriano.database.DatabaseConnection;
import org.adriano.models.Car;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarService {
    
    public boolean addCar(Car car) {
        String query = "INSERT INTO cars (model, manufacturer, category, mileage, daily_rate, engine_size, available) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, car.getModel());
            pstmt.setString(2, car.getManufacturer());
            pstmt.setString(3, car.getCategory());
            pstmt.setInt(4, car.getMileage());
            pstmt.setDouble(5, car.getDailyRate());
            pstmt.setDouble(6, car.getEngineSize());
            pstmt.setBoolean(7, car.isAvailable());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding car: " + e.getMessage());
            return false;
        }
    }
    
    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        String query = "SELECT * FROM cars ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Car car = new Car(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getString("manufacturer"),
                    rs.getInt("mileage"),
                    rs.getDouble("daily_rate"),
                    rs.getBoolean("available"),
                    rs.getString("category"),
                    rs.getDouble("engine_size")
                );
                cars.add(car);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving cars: " + e.getMessage());
        }
        
        return cars;
    }
    
    public List<Car> searchCars(String model, boolean availableOnly) {
        List<Car> cars = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM cars WHERE 1=1");
        
        if (model != null && !model.isEmpty()) {
            query.append(" AND model ILIKE ?");
        }
        if (availableOnly) {
            query.append(" AND available = true");
        }
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            
            int paramIndex = 1;
            if (model != null && !model.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + model + "%");
            }
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Car car = new Car(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getString("manufacturer"),
                    rs.getInt("mileage"),
                    rs.getDouble("daily_rate"),
                    rs.getBoolean("available"),
                    rs.getString("category"),
                    rs.getDouble("engine_size")
                );
                cars.add(car);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching cars: " + e.getMessage());
        }
        
        return cars;
    }
    
    public Car getCarById(int id) {
        String query = "SELECT * FROM cars WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Car(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getString("manufacturer"),
                    rs.getInt("mileage"),
                    rs.getDouble("daily_rate"),
                    rs.getBoolean("available"),
                    rs.getString("category"),
                    rs.getDouble("engine_size")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving car: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateCarAvailability(int carId, boolean available) {
        String query = "UPDATE cars SET available = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setBoolean(1, available);
            pstmt.setInt(2, carId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating car availability: " + e.getMessage());
            return false;
        }
    }
    
        
    public boolean deleteCar(int carId) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Check if car has active bookings
            if (hasActiveBookings(carId, conn)) {
                System.err.println("Cannot delete car: Car has active bookings");
                conn.rollback();
                return false;
            }
            
            // Delete non-active bookings and their related invoices first
            deleteNonActiveBookingsAndInvoices(carId, conn);
            
            // Now delete the car
            String deleteCarQuery = "DELETE FROM cars WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteCarQuery)) {
                pstmt.setInt(1, carId);
                int rowsAffected = pstmt.executeUpdate();
                
                if (rowsAffected > 0) {
                    conn.commit(); // Commit transaction
                    return true;
                } else {
                    conn.rollback();
                    return false;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting car: " + e.getMessage());
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException rollbackEx) {
                System.err.println("Error rolling back transaction: " + rollbackEx.getMessage());
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    
    public boolean hasActiveBookings(int carId, Connection conn) throws SQLException {
        String query = "SELECT COUNT(*) FROM bookings WHERE car_id = ? AND status = 'ACTIVE'";
        
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, carId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
        
        return false;
    }
    
    public void deleteNonActiveBookingsAndInvoices(int carId, Connection conn) throws SQLException {
        // First get all non-active booking IDs for this car
        String getBookingsQuery = "SELECT id FROM bookings WHERE car_id = ? AND status != 'ACTIVE'";
        
        try (PreparedStatement getStmt = conn.prepareStatement(getBookingsQuery)) {
            getStmt.setInt(1, carId);
            ResultSet rs = getStmt.executeQuery();
            
            // Delete invoices for each non-active booking
            while (rs.next()) {
                int bookingId = rs.getInt("id");
                deleteInvoicesForBooking(bookingId, conn);
            }
            
            // Now delete the non-active bookings
            String deleteBookingsQuery = "DELETE FROM bookings WHERE car_id = ? AND status != 'ACTIVE'";
            try (PreparedStatement deleteStmt = conn.prepareStatement(deleteBookingsQuery)) {
                deleteStmt.setInt(1, carId);
                deleteStmt.executeUpdate();
            }
        }
    }
    
    public void deleteInvoicesForBooking(int bookingId, Connection conn) throws SQLException {
        String query = "DELETE FROM invoices WHERE booking_id = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, bookingId);
            pstmt.executeUpdate();
        }
    }
}
