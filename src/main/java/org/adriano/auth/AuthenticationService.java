package org.adriano.auth;

import org.adriano.database.DatabaseConnection;
import org.adriano.models.Clerk;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthenticationService
{
    
    public Clerk login(String username, String password)
    {
        String query = "SELECT * FROM clerks WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query))
        {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next())
            {
                return new Clerk(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("surname"),
                    rs.getString("gender"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
            
        } catch (SQLException e)
        {
            System.err.println("Login error: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean registerClerk(Clerk clerk)
    {
        String query = "INSERT INTO clerks (name, surname, gender, email, phone, username, password) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query))
        {
            
            pstmt.setString(1, clerk.getName());
            pstmt.setString(2, clerk.getSurname());
            pstmt.setString(3, clerk.getGender());
            pstmt.setString(4, clerk.getEmail());
            pstmt.setString(5, clerk.getPhone());
            pstmt.setString(6, clerk.getUsername());
            pstmt.setString(7, clerk.getPassword());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e)
        {
            System.err.println("Registration error: " + e.getMessage());
            return false;
        }
    }
}
