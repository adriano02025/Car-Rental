package org.adriano.services;

import org.adriano.database.DatabaseConnection;
import org.adriano.models.Invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {
    
    public int generateInvoice(int bookingId, double subtotal) {
        Invoice invoice = new Invoice(0, bookingId, subtotal);
        
        String query = "INSERT INTO invoices (booking_id, subtotal, vat, total, issue_date) " +
                      "VALUES (?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, invoice.getBookingId());
            pstmt.setDouble(2, invoice.getSubtotal());
            pstmt.setDouble(3, invoice.getVat());
            pstmt.setDouble(4, invoice.getTotal());
            pstmt.setTimestamp(5, Timestamp.valueOf(invoice.getIssueDate()));
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error generating invoice: " + e.getMessage());
        }
        
        return -1;
    }
    
    public Invoice getInvoiceByBookingId(int bookingId) {
        String query = "SELECT * FROM invoices WHERE booking_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Invoice invoice = new Invoice();
                invoice.setId(rs.getInt("id"));
                invoice.setBookingId(rs.getInt("booking_id"));
                invoice.setSubtotal(rs.getDouble("subtotal"));
                invoice.setVat(rs.getDouble("vat"));
                invoice.setTotal(rs.getDouble("total"));
                invoice.setIssueDate(rs.getTimestamp("issue_date").toLocalDateTime());
                return invoice;
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving invoice: " + e.getMessage());
        }
        
        return null;
    }
    
    public List<Invoice> getAllInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        String query = "SELECT * FROM invoices ORDER BY issue_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Invoice invoice = new Invoice();
                invoice.setId(rs.getInt("id"));
                invoice.setBookingId(rs.getInt("booking_id"));
                invoice.setSubtotal(rs.getDouble("subtotal"));
                invoice.setVat(rs.getDouble("vat"));
                invoice.setTotal(rs.getDouble("total"));
                invoice.setIssueDate(rs.getTimestamp("issue_date").toLocalDateTime());
                invoices.add(invoice);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving invoices: " + e.getMessage());
        }
        
        return invoices;
    }
}
