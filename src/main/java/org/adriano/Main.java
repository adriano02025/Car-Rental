package org.adriano;

import org.adriano.database.DatabaseSetup;
import org.adriano.gui.RegisterFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  CAR RENTAL MANAGEMENT SYSTEM");
        System.out.println("===========================================");
        System.out.println();
        
        System.out.println("Initializing database...");
        DatabaseSetup.createTables();
        System.out.println();
        
        System.out.println("Starting application...");
        System.out.println("Note: A default admin account is created:");
        System.out.println("  Username: admin");
        System.out.println("  Password: admin123");
        System.out.println();
        
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Could not set system look and feel: " + e.getMessage());
            }
            
            RegisterFrame registerFrame = new RegisterFrame();
            registerFrame.setVisible(true);
        });
    }
}