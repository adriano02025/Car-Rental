package org.adriano.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.text.FontWeight;
import org.adriano.models.Booking;
import org.adriano.models.Car;
import org.adriano.models.Customer;
import org.adriano.services.BookingService;
import org.adriano.services.CarService;
import org.adriano.services.InvoiceService;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.BorderWidths;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CustomerDashboardFX extends Application {
    private Customer customer;
    private CarService carService;
    private BookingService bookingService;
    private InvoiceService invoiceService;
    private TableView<Car> carTable;
    private TextField searchField, startDateField, endDateField;
    private Label costLabel;

    public CustomerDashboardFX(Customer customer) {
        this.customer = customer;
        this.carService = new CarService();
        this.bookingService = new BookingService();
        this.invoiceService = new InvoiceService();
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Car Rental System - Customer Portal");
        primaryStage.setWidth(1100);
        primaryStage.setHeight(700);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Header Panel
        VBox headerPane = new VBox(10);
        headerPane.setStyle("-fx-background-color: #34495E;");
        headerPane.setPadding(new Insets(10));
        
        HBox headerContent = new HBox(20);
        headerContent.setAlignment(Pos.CENTER_LEFT);
        
        Label titleLabel = new Label("Available Cars for Rent");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.WHITE);
        
        Label userLabel = new Label("Welcome, " + customer.getName() + " " + customer.getSurname());
        userLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        userLabel.setTextFill(Color.WHITE);
        
        HBox.setHgrow(titleLabel, Priority.ALWAYS);
        headerContent.getChildren().addAll(titleLabel, userLabel);
        headerPane.getChildren().add(headerContent);
        
        // Car Table
        TableColumn<Car, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Car, String> manufacturerColumn = new TableColumn<>("Manufacturer");
        manufacturerColumn.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        
        TableColumn<Car, String> modelColumn = new TableColumn<>("Model");
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        
        TableColumn<Car, String> categoryColumn = new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        
        TableColumn<Car, String> engineColumn = new TableColumn<>("Engine Size");
        engineColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getEngineSize() + "L"));
        
        TableColumn<Car, String> mileageColumn = new TableColumn<>("Mileage");
        mileageColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getMileage() + " km"));
        
        TableColumn<Car, String> rateColumn = new TableColumn<>("Daily Rate (€)");
        rateColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(String.format("%.2f", cellData.getValue().getDailyRate())));
        
        TableColumn<Car, String> availableColumn = new TableColumn<>("Available");
        availableColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().isAvailable() ? "Yes" : "No"));
        
        carTable = new TableView<>();
        carTable.getColumns().addAll(idColumn, manufacturerColumn, modelColumn, 
            categoryColumn, engineColumn, mileageColumn, rateColumn, availableColumn);
        carTable.setRowFactory(tv -> {
            TableRow<Car> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    // Double-click to select
                }
            });
            return row;
        });
        
        // Booking Panel
        VBox bookingPane = new VBox(10);
        bookingPane.setBorder(new Border(new BorderStroke(Color.LIGHTGRAY, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(1))));
        bookingPane.setPadding(new Insets(10));
        
        Label bookingTitle = new Label("Book a Car");
        bookingTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        // Search Panel
        HBox searchPane = new HBox(10);
        searchPane.setAlignment(Pos.CENTER_LEFT);
        searchField = new TextField();
        searchField.setPromptText("Enter car model...");
        searchPane.getChildren().addAll(new Label("Search:"), searchField);
        
        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> searchCars());
        
        Button showAllButton = new Button("Show All");
        showAllButton.setOnAction(e -> loadAvailableCars());
        
        searchPane.getChildren().addAll(searchButton, showAllButton);
        
        // Date Panel
        GridPane datePane = new GridPane();
        datePane.setHgap(10);
        datePane.setVgap(10);
        datePane.setPadding(new Insets(10));
        
        datePane.add(new Label("Start Date (YYYY-MM-DD):"), 0, 0);
        startDateField = new TextField(java.time.LocalDate.now().toString());
        datePane.add(startDateField, 1, 0);
        
        datePane.add(new Label("End Date (YYYY-MM-DD):"), 0, 1);
        endDateField = new TextField(java.time.LocalDate.now().plusDays(3).toString());
        datePane.add(endDateField, 1, 1);
        
        datePane.add(new Label("Estimated Cost:"), 0, 2);
        costLabel = new Label("€0.00");
        costLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        costLabel.setTextFill(Color.web("#2E7D32"));
        datePane.add(costLabel, 1, 2);
        
        // Buttons
        HBox buttonPane = new HBox(10);
        buttonPane.setAlignment(Pos.CENTER);
        
        Button calculateButton = new Button("Calculate Cost");
        calculateButton.setOnAction(e -> calculateCost());
        
        Button bookButton = new Button("Book Selected Car");
        bookButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: black;");
        bookButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        bookButton.setOnAction(e -> bookCar());
        
        buttonPane.getChildren().addAll(calculateButton, bookButton);
        
        bookingPane.getChildren().addAll(bookingTitle, searchPane, datePane, buttonPane);
        
        // Layout
        mainPane.setTop(headerPane);
        mainPane.setCenter(carTable);
        mainPane.setBottom(bookingPane);
        
        Scene scene = new Scene(mainPane);
        primaryStage.setScene(scene);
        primaryStage.show();
        
        loadAvailableCars();
    }
    
    private void loadAvailableCars() {
        carTable.setItems(FXCollections.observableArrayList(carService.searchCars(null, null, null, null, true)));
    }

    private void searchCars() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadAvailableCars();
            return;
        }

        carTable.setItems(FXCollections.observableArrayList(carService.searchCars(null, null, searchTerm, null, true)));

        if (carTable.getItems().isEmpty()) {
            showAlert("Search Results", "No cars found matching your search.");
        }
    }

    private void calculateCost() {
        Car selectedCar = carTable.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            showAlert("Selection Error", "Please select a car first.");
            return;
        }

        try {
            java.time.LocalDate startDate = java.time.LocalDate.parse(startDateField.getText().trim());
            java.time.LocalDate endDate = java.time.LocalDate.parse(endDateField.getText().trim());

            if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
                showAlert("Date Error", "End date must be after start date.");
                return;
            }

            double cost = bookingService.calculateBookingCost(selectedCar.getId(), startDate, endDate);
            costLabel.setText(String.format("€%.2f", cost));

        } catch (Exception e) {
            showAlert("Error", "Error calculating cost: " + e.getMessage());
        }
    }

    private void bookCar() {
        Car selectedCar = carTable.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            showAlert("Selection Error", "Please select a car to book.");
            return;
        }

        try {
            java.time.LocalDate startDate = java.time.LocalDate.parse(startDateField.getText().trim());
            java.time.LocalDate endDate = java.time.LocalDate.parse(endDateField.getText().trim());

            if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
                showAlert("Date Error", "End date must be after start date.");
                return;
            }

            double totalCost = bookingService.calculateBookingCost(selectedCar.getId(), startDate, endDate);

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirm Booking");
            confirm.setHeaderText(null);
            confirm.setContentText(String.format(
                "Confirm booking:\n\nCar: %s %s\nStart: %s\nEnd: %s\nTotal Cost: €%.2f\n\nProceed?",
                selectedCar.getManufacturer(), selectedCar.getModel(), startDate, endDate, totalCost));
            
            if (confirm.showAndWait().get() == ButtonType.OK) {
                Booking booking = new Booking(0, customer.getId(), selectedCar.getId(), 
                    startDate, endDate, totalCost, "ACTIVE", 1);
                
                int bookingId = bookingService.createBooking(booking);
                if (bookingId > 0) {
                    int invoiceId = invoiceService.generateInvoice(bookingId, totalCost);
                    
                    double vat = totalCost * 0.20;
                    double total = totalCost + vat;
                    
                    String message = String.format(
                        "Booking Successful!\n\n" +
                        "Booking ID: %d\n" +
                        "Invoice ID: %d\n\n" +
                        "Subtotal: €%.2f\n" +
                        "VAT (20%%): €%.2f\n" +
                        "Total: €%.2f\n\n" +
                        "Thank you for your booking!",
                        bookingId, invoiceId, totalCost, vat, total
                    );
                    
                    showAlert("Booking Confirmed", message);
                    
                    loadAvailableCars();
                    costLabel.setText("€0.00");
                    startDateField.setText(java.time.LocalDate.now().toString());
                    endDateField.setText(java.time.LocalDate.now().plusDays(3).toString());
                } else {
                    showAlert("Booking Error", "Failed to create booking. Please try again.");
                }
            }

        } catch (Exception e) {
            showAlert("Error", "Error creating booking: " + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
