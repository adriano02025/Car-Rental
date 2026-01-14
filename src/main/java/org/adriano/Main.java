package org.adriano;

import org.adriano.database.DatabaseSetup;
import org.adriano.gui.RegisterFrameFX;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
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
        
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) {
        RegisterFrameFX registerFrame = new RegisterFrameFX();
        registerFrame.show();
    }
}