package org.adriano.gui;

import org.adriano.auth.SessionManager;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainDashboardFX extends Application {
    
    private Button logoutButton;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Car Rental System - Dashboard");
        primaryStage.setWidth(900);
        primaryStage.setHeight(600);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Header Panel
        VBox headerPane = new VBox(10);
        headerPane.setStyle("-fx-background-color: #34495E;");
        headerPane.setPadding(new Insets(10));
        
        HBox headerContent = new HBox(20);
        headerContent.setAlignment(Pos.CENTER_LEFT);
        
        Label titleLabel = new Label("Car Rental Management System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.WHITE);
        
        Label userLabel = new Label("Logged in as: " + SessionManager.getCurrentClerk().getName());
        userLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        userLabel.setTextFill(Color.WHITE);
        
        HBox.setHgrow(titleLabel, Priority.ALWAYS);
        headerContent.getChildren().addAll(titleLabel, userLabel);
        headerPane.getChildren().add(headerContent);
        
        // Center Panel with Buttons
        GridPane centerPane = new GridPane();
        centerPane.setHgap(20);
        centerPane.setVgap(20);
        centerPane.setPadding(new Insets(30));
        centerPane.setAlignment(Pos.CENTER);
        
        // Create buttons
        Button carManagementButton = createDashboardButton("Car Management", "Manage cars in the system");
        carManagementButton.setOnAction(e -> openCarManagement());
        
        Button customerManagementButton = createDashboardButton("Customer Management", "Manage customer records");
        customerManagementButton.setOnAction(e -> openCustomerManagement());
        
        Button bookingManagementButton = createDashboardButton("Booking Management", "Create and manage bookings");
        bookingManagementButton.setOnAction(e -> openBookingManagement());
        
        Button invoiceManagementButton = createDashboardButton("Invoice Management", "View and manage invoices");
        invoiceManagementButton.setOnAction(e -> openInvoiceManagement());

        logoutButton = createDashboardButton("Logout", "Exit the system");
        logoutButton.setOnAction(e -> logout());
        
        // Add buttons to grid (2x2 layout)
        centerPane.add(carManagementButton, 0, 0);
        centerPane.add(customerManagementButton, 0, 1);
        centerPane.add(bookingManagementButton, 1, 0);
        centerPane.add(invoiceManagementButton, 1, 1);
        centerPane.add(logoutButton, 2, 0);
        
        // Add panels to main pane
        mainPane.setTop(headerPane);
        mainPane.setCenter(centerPane);
        
        Scene scene = new Scene(mainPane);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private Button createDashboardButton(String title, String description) {
        Button button = new Button();
        button.setText(title + "\n" + description);
        button.setPrefSize(200, 100);
        button.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        button.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #cccccc; -fx-border-width: 1;");
        return button;
    }
    
    private void openCarManagement() {
        CarManagementPanelFX carPanel = new CarManagementPanelFX();
        carPanel.display();
    }
    
    private void openCustomerManagement() {
        CustomerManagementPanelFX customerPanel = new CustomerManagementPanelFX();
        customerPanel.display();
    }
    
    private void openBookingManagement() {
        BookingManagementPanelFX bookingPanel = new BookingManagementPanelFX();
        bookingPanel.display();
    }
    
    private void openInvoiceManagement() {
        InvoiceManagementPanelFX invoicePanel = new InvoiceManagementPanelFX();
        invoicePanel.display();
    }
    
    private void logout() {
        // Show confirmation dialog (would need custom dialog in JavaFX)
        SessionManager.logout();
        // Open login window
        LoginFrameFX loginFrame = new LoginFrameFX();
        loginFrame.show();
        // Close current window
        ((Stage) ((Button) logoutButton).getScene().getWindow()).close();
    }
}
