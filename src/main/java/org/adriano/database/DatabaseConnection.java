package org.adriano.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection
{
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "adri1234";
    
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException
    {
        if (connection == null || connection.isClosed())
        {
            try
            {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection established successfully.");
            }
            catch (ClassNotFoundException e)
            {
                throw new SQLException("PostgreSQL JDBC Driver not found.", e);
            }
        }
        return connection;
    }

    public static void closeConnection()
    {
        if (connection != null)
        {
            try
            {
                connection.close();
                System.out.println("Database connection closed.");
            }
            catch (SQLException e)
            {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }
}
