package org.adriano.services;

import org.adriano.auth.SessionManager;
import org.adriano.database.DatabaseConnection;
import org.adriano.models.Booking;
import org.adriano.models.Car;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private CarService carService = new CarService();
    
    public int createBooking(Booking booking) {
        String query = "INSERT INTO bookings (customer_id, car_id, start_date, end_date, total_cost, status, clerk_id) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, booking.getCustomerId());
            pstmt.setInt(2, booking.getCarId());
            pstmt.setDate(3, Date.valueOf(booking.getStartDate()));
            pstmt.setDate(4, Date.valueOf(booking.getEndDate()));
            pstmt.setDouble(5, booking.getTotalCost());
            pstmt.setString(6, booking.getStatus());
            pstmt.setInt(7, booking.getClerkId());
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int bookingId = rs.getInt(1);
                carService.updateCarAvailability(booking.getCarId(), false);
                return bookingId;
            }
            
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
        }
        
        return -1;
    }
    
    public double calculateBookingCost(int carId, LocalDate startDate, LocalDate endDate) {
        Car car = carService.getCarById(carId);
        if (car != null) {
            long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
            if (days < 1) days = 1;
            return car.getDailyRate() * days;
        }
        return 0.0;
    }
    
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT * FROM bookings ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Booking booking = new Booking(
                    rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getInt("car_id"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("end_date").toLocalDate(),
                    rs.getDouble("total_cost"),
                    rs.getString("status"),
                    rs.getInt("clerk_id")
                );
                bookings.add(booking);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving bookings: " + e.getMessage());
        }
        
        return bookings;
    }
    
    public Booking getBookingById(int id) {
        String query = "SELECT * FROM bookings WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Booking(
                    rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getInt("car_id"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("end_date").toLocalDate(),
                    rs.getDouble("total_cost"),
                    rs.getString("status"),
                    rs.getInt("clerk_id")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving booking: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateBooking(Booking booking) {
        String query = "UPDATE bookings SET customer_id = ?, car_id = ?, start_date = ?, end_date = ?, " +
                      "total_cost = ?, status = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, booking.getCustomerId());
            pstmt.setInt(2, booking.getCarId());
            pstmt.setDate(3, Date.valueOf(booking.getStartDate()));
            pstmt.setDate(4, Date.valueOf(booking.getEndDate()));
            pstmt.setDouble(5, booking.getTotalCost());
            pstmt.setString(6, booking.getStatus());
            pstmt.setInt(7, booking.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating booking: " + e.getMessage());
            return false;
        }
    }
    
    public boolean cancelBooking(int bookingId) {
        Booking booking = getBookingById(bookingId);
        if (booking != null) {
            booking.setStatus("CANCELLED");
            boolean updated = updateBooking(booking);
            if (updated) {
                carService.updateCarAvailability(booking.getCarId(), true);
            }
            return updated;
        }
        return false;
    }
}
