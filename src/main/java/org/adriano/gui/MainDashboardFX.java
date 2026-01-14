package org.adriano.gui;

import org.adriano.auth.SessionManager;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainDashboardFX extends Application {
    
    private Button logoutButton;
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Car Rental System - Dashboard");
        primaryStage.setWidth(1000);
        primaryStage.setHeight(700);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Header Panel with gradient
        VBox headerPane = new VBox(10);
        LinearGradient headerGradient = new LinearGradient(0, 0, 1, 0, true, null,
            new Stop(0, Color.web("#2C3E50")),
            new Stop(1, Color.web("#3498DB")));
        headerPane.setStyle("-fx-background-color: linear-gradient(to right, #2C3E50, #3498DB);");
        headerPane.setPadding(new Insets(15));
        headerPane.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.3)));
        
        HBox headerContent = new HBox(20);
        headerContent.setAlignment(Pos.CENTER_LEFT);
        
        Label titleLabel = new Label("Car Rental Management System");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.WHITE);
        titleLabel.setEffect(new DropShadow(2, Color.rgb(0, 0, 0, 0.5)));
        
        Label userLabel = new Label("👤 " + SessionManager.getCurrentClerk().getName());
        userLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
        userLabel.setTextFill(Color.web("#E8F6F3"));
        
        HBox.setHgrow(titleLabel, Priority.ALWAYS);
        headerContent.getChildren().addAll(titleLabel, userLabel);
        headerPane.getChildren().add(headerContent);
        
        // Center Panel with modern cards
        GridPane centerPane = new GridPane();
        centerPane.setHgap(25);
        centerPane.setVgap(25);
        centerPane.setPadding(new Insets(40));
        centerPane.setAlignment(Pos.CENTER);
        centerPane.setStyle("-fx-background-color: #F8F9FA;");
        
        // Create modern card buttons
        Button carManagementButton = createModernCardButton("","Car Management", "Manage vehicles in fleet");
        carManagementButton.setOnAction(e -> openCarManagement());
        
        Button customerManagementButton = createModernCardButton("👥", "Customer Management", "Manage customer records");
        customerManagementButton.setOnAction(e -> openCustomerManagement());
        
        Button bookingManagementButton = createModernCardButton("📅", "Booking Management", "Create and manage bookings");
        bookingManagementButton.setOnAction(e -> openBookingManagement());
        
        Button invoiceManagementButton = createModernCardButton("🧾", "Invoice Management", "View and manage invoices");
        invoiceManagementButton.setOnAction(e -> openInvoiceManagement());

        Button logoutButton = createModernCardButton("🚪", "Logout", "Exit the system");
        logoutButton.setOnAction(e -> logout());
        
        // Add buttons to grid (2x2 layout with logout centered)
        centerPane.add(carManagementButton, 0, 0);
        centerPane.add(customerManagementButton, 1, 0);
        centerPane.add(bookingManagementButton, 0, 1);
        centerPane.add(invoiceManagementButton, 1, 1);
        
        // Logout button centered below
        GridPane.setHalignment(logoutButton, HPos.CENTER);
        centerPane.add(logoutButton, 0, 2, 2, 1);
        
        // Add panels to main pane
        mainPane.setTop(headerPane);
        mainPane.setCenter(centerPane);
        
        Scene scene = new Scene(mainPane);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private Button createModernCardButton(String icon, String title, String description) {
        VBox cardContent = new VBox(8);
        cardContent.setAlignment(Pos.CENTER);
        
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("Segoe UI Emoji", FontWeight.NORMAL, 32));
        
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#2C3E50"));
        
        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 12));
        descLabel.setTextFill(Color.web("#7F8C8D"));
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(180);
        
        cardContent.getChildren().addAll(iconLabel, titleLabel, descLabel);
        
        Button button = new Button();
        button.setGraphic(cardContent);
        button.setPrefSize(220, 140);
        button.setStyle(
            "-fx-background-color: white; " +
            "-fx-border-color: #E8E8E8; " +
            "-fx-border-width: 1; " +
            "-fx-border-radius: 12; " +
            "-fx-background-radius: 12; " +
            "-fx-cursor: hand;"
        );
        button.setEffect(new DropShadow(8, Color.rgb(0, 0, 0, 0.1)));
        
        // Hover effects
        button.setOnMouseEntered(e -> {
            button.setStyle(
                "-fx-background-color: #F0F8FF; " +
                "-fx-border-color: #3498DB; " +
                "-fx-border-width: 2; " +
                "-fx-border-radius: 12; " +
                "-fx-background-radius: 12; " +
                "-fx-cursor: hand;"
            );
            button.setEffect(new DropShadow(12, Color.rgb(52, 152, 219, 0.3)));
        });
        
        button.setOnMouseExited(e -> {
            button.setStyle(
                "-fx-background-color: white; " +
                "-fx-border-color: #E8E8E8; " +
                "-fx-border-width: 1; " +
                "-fx-border-radius: 12; " +
                "-fx-background-radius: 12; " +
                "-fx-cursor: hand;"
            );
            button.setEffect(new DropShadow(8, Color.rgb(0, 0, 0, 0.1)));
        });
        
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
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Logout");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to logout?");
        
        if (confirm.showAndWait().get() == ButtonType.OK) {
            SessionManager.logout();
            LoginFrameFX loginFrame = new LoginFrameFX();
            loginFrame.show();
            ((Stage) logoutButton.getScene().getWindow()).close();
        }
    }
}
