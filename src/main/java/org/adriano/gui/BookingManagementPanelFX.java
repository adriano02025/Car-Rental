package org.adriano.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.text.FontWeight;
import org.adriano.models.Booking;
import org.adriano.services.BookingService;
import org.adriano.services.InvoiceService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BookingManagementPanelFX extends Stage {
    private final BookingService bookingService;
    private final InvoiceService invoiceService;
    private TableView<Booking> bookingTable;

    public BookingManagementPanelFX() {
        this.bookingService = new BookingService();
        this.invoiceService = new InvoiceService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Booking Management - View Only");
        setWidth(1000);
        setHeight(600);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Title
        Label titleLabel = new Label("Booking Management (View Only)");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Booking Table
        TableColumn<Booking, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Booking, Integer> customerIdColumn = new TableColumn<>("Customer ID");
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        
        TableColumn<Booking, Integer> carIdColumn = new TableColumn<>("Car ID");
        carIdColumn.setCellValueFactory(new PropertyValueFactory<>("carId"));
        
        TableColumn<Booking, String> startDateColumn = new TableColumn<>("Start Date");
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        
        TableColumn<Booking, String> endDateColumn = new TableColumn<>("End Date");
        endDateColumn.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        
        TableColumn<Booking, String> costColumn = new TableColumn<>("Total Cost");
        costColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty("€" + String.format("%.2f", cellData.getValue().getTotalCost())));
        
        TableColumn<Booking, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        TableColumn<Booking, Integer> clerkIdColumn = new TableColumn<>("Clerk ID");
        clerkIdColumn.setCellValueFactory(new PropertyValueFactory<>("clerkId"));
        
        bookingTable = new TableView<>();
        bookingTable.getColumns().addAll(idColumn, customerIdColumn, carIdColumn, 
            startDateColumn, endDateColumn, costColumn, statusColumn, clerkIdColumn);
        bookingTable.setEditable(false);
        bookingTable.setRowFactory(tv -> {
            TableRow<Booking> row = new TableRow<>();
            row.setPrefHeight(25);
            return row;
        });
        
        // Buttons
        HBox buttonPane = new HBox(10);
        buttonPane.setAlignment(Pos.CENTER);
        buttonPane.setPadding(new Insets(10));
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> loadBookings());
        
        Button cancelButton = new Button("Cancel Selected Booking");
        cancelButton.setStyle("-fx-background-color: #F44336; -fx-text-fill: black;");
        cancelButton.setOnAction(e -> cancelBooking());
        
        Button generateInvoiceButton = new Button("Generate Invoice");
        generateInvoiceButton.setOnAction(e -> generateInvoice());
        
        buttonPane.getChildren().addAll(refreshButton, cancelButton, generateInvoiceButton);
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().add(titleLabel);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(bookingTable);
        mainPane.setBottom(buttonPane);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
        
        loadBookings();
    }

    private void loadBookings() {
        bookingTable.setItems(FXCollections.observableArrayList(bookingService.getAllBookings()));
    }

    private void cancelBooking() {
        Booking selectedBooking = bookingTable.getSelectionModel().getSelectedItem();
        if (selectedBooking == null) {
            showAlert("Selection Error", "Please select a booking to cancel.");
            return;
        }

        int bookingId = selectedBooking.getId();
        String status = selectedBooking.getStatus();

        if (status.equals("CANCELLED")) {
            showAlert("Already Cancelled", "This booking is already cancelled.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Cancellation");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to cancel booking ID: " + bookingId + "?");
        
        if (confirm.showAndWait().get() == ButtonType.OK) {
            if (bookingService.cancelBooking(bookingId)) {
                showAlert("Success", "Booking cancelled successfully!");
                loadBookings();
            } else {
                showAlert("Error", "Failed to cancel booking.");
            }
        }
    }

    private void generateInvoice() {
        Booking selectedBooking = bookingTable.getSelectionModel().getSelectedItem();
        if (selectedBooking == null) {
            showAlert("Selection Error", "Please select a booking to generate invoice.");
            return;
        }

        int bookingId = selectedBooking.getId();
        double totalCost = selectedBooking.getTotalCost();
        
        int invoiceId = invoiceService.generateInvoice(bookingId, totalCost);
        if (invoiceId > 0) {
            double vat = totalCost * 0.20;
            double total = totalCost + vat;
            
            String message = String.format(
                "Invoice Generated!\n\n" +
                "Booking ID: %d\n" +
                "Invoice ID: %d\n\n" +
                "Subtotal: €%.2f\n" +
                "VAT (20%%): €%.2f\n" +
                "Total: €%.2f",
                bookingId, invoiceId, totalCost, vat, total
            );
            
            showAlert("Invoice Generated", message);
        } else {
            showAlert("Error", "Failed to generate invoice.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void display() {
        show();
    }
}
