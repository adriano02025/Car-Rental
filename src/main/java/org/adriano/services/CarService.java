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
    
    public List<Car> searchCars(String category, String manufacturer, String model, Double maxDailyRate, Boolean availableOnly) {
        List<Car> cars = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM cars WHERE 1=1");
        
        if (category != null && !category.isEmpty()) {
            query.append(" AND category ILIKE ?");
        }
        if (manufacturer != null && !manufacturer.isEmpty()) {
            query.append(" AND manufacturer ILIKE ?");
        }
        if (model != null && !model.isEmpty()) {
            query.append(" AND model ILIKE ?");
        }
        if (maxDailyRate != null) {
            query.append(" AND daily_rate <= ?");
        }
        if (availableOnly != null && availableOnly) {
            query.append(" AND available = true");
        }
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            
            int paramIndex = 1;
            if (category != null && !category.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + category + "%");
            }
            if (manufacturer != null && !manufacturer.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + manufacturer + "%");
            }
            if (model != null && !model.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + model + "%");
            }
            if (maxDailyRate != null) {
                pstmt.setDouble(paramIndex++, maxDailyRate);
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
    
    public boolean updateCar(Car car) {
        String query = "UPDATE cars SET model = ?, manufacturer = ?, category = ?, mileage = ?, " +
                      "daily_rate = ?, engine_size = ?, available = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, car.getModel());
            pstmt.setString(2, car.getManufacturer());
            pstmt.setString(3, car.getCategory());
            pstmt.setInt(4, car.getMileage());
            pstmt.setDouble(5, car.getDailyRate());
            pstmt.setDouble(6, car.getEngineSize());
            pstmt.setBoolean(7, car.isAvailable());
            pstmt.setInt(8, car.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating car: " + e.getMessage());
            return false;
        }
    }
    
    public boolean deleteCar(int carId) {
        String query = "DELETE FROM cars WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, carId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting car: " + e.getMessage());
            return false;
        }
    }
}
