package org.adriano.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.text.FontWeight;
import org.adriano.models.Car;
import org.adriano.services.CarService;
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

public class CarManagementPanelFX extends Stage {
    private CarService carService;
    private TableView<Car> carTable;
    private TextField modelField, manufacturerField, categoryField, mileageField, dailyRateField, engineSizeField;
    private CheckBox availableCheckBox;
    private Button addButton, deleteButton;

    public CarManagementPanelFX() {
        this.carService = new CarService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Management");
        setWidth(1000);
        setHeight(600);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Title
        Label titleLabel = new Label("Car Management");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Car Table
        TableColumn<Car, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Car, String> modelColumn = new TableColumn<>("Model");
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        
        TableColumn<Car, String> manufacturerColumn = new TableColumn<>("Manufacturer");
        manufacturerColumn.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        
        TableColumn<Car, String> categoryColumn = new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        
        TableColumn<Car, Integer> mileageColumn = new TableColumn<>("Mileage");
        mileageColumn.setCellValueFactory(new PropertyValueFactory<>("mileage"));
        
        TableColumn<Car, String> rateColumn = new TableColumn<>("Daily Rate");
        rateColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty("€" + String.format("%.2f", cellData.getValue().getDailyRate())));
        
        TableColumn<Car, String> engineColumn = new TableColumn<>("Engine Size");
        engineColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getEngineSize() + "L"));
        
        TableColumn<Car, String> availableColumn = new TableColumn<>("Available");
        availableColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().isAvailable() ? "Yes" : "No"));
        
        carTable = new TableView<>();
        carTable.getColumns().addAll(idColumn, modelColumn, manufacturerColumn, 
            categoryColumn, mileageColumn, rateColumn, engineColumn, availableColumn);
        carTable.setEditable(false);
        
        // Form Panel
        VBox formPane = new VBox(10);
        formPane.setBorder(new Border(new BorderStroke(Color.LIGHTGRAY, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(1))));
        formPane.setPadding(new Insets(10));
        formPane.setPrefWidth(250);
        
        Label formTitle = new Label("Add New Car");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        // Form fields
        GridPane fieldPane = new GridPane();
        fieldPane.setHgap(5);
        fieldPane.setVgap(5);
        
        fieldPane.add(new Label("Model:"), 0, 0);
        modelField = new TextField();
        fieldPane.add(modelField, 1, 0);
        
        fieldPane.add(new Label("Manufacturer:"), 0, 1);
        manufacturerField = new TextField();
        fieldPane.add(manufacturerField, 1, 1);
        
        fieldPane.add(new Label("Category:"), 0, 2);
        categoryField = new TextField();
        fieldPane.add(categoryField, 1, 2);
        
        fieldPane.add(new Label("Mileage:"), 0, 3);
        mileageField = new TextField();
        fieldPane.add(mileageField, 1, 3);
        
        fieldPane.add(new Label("Daily Rate:"), 0, 4);
        dailyRateField = new TextField();
        fieldPane.add(dailyRateField, 1, 4);
        
        fieldPane.add(new Label("Engine Size:"), 0, 5);
        engineSizeField = new TextField();
        fieldPane.add(engineSizeField, 1, 5);
        
        fieldPane.add(new Label("Available:"), 0, 6);
        availableCheckBox = new CheckBox();
        availableCheckBox.setSelected(true);
        fieldPane.add(availableCheckBox, 1, 6);
        
        // Buttons
        HBox buttonPane = new HBox(10);
        buttonPane.setAlignment(Pos.CENTER);
        
        addButton = new Button("Add Car");
        addButton.setOnAction(e -> addCar());
        
        deleteButton = new Button("Delete Selected Car");
        deleteButton.setStyle("-fx-background-color: #F44336; -fx-text-fill: black;");
        deleteButton.setOnAction(e -> deleteCar());
        
        buttonPane.getChildren().addAll(addButton, deleteButton);
        
        formPane.getChildren().addAll(formTitle, fieldPane, buttonPane);
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().add(titleLabel);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(carTable);
        mainPane.setRight(formPane);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
        
        loadCars();
    }

    private void loadCars() {
        carTable.setItems(FXCollections.observableArrayList(carService.getAllCars()));
    }

    private void addCar() {
        try {
            String model = modelField.getText().trim();
            String manufacturer = manufacturerField.getText().trim();
            String category = categoryField.getText().trim();
            String mileageStr = mileageField.getText().trim();
            String rateStr = dailyRateField.getText().trim();
            String engineStr = engineSizeField.getText().trim();
            boolean available = availableCheckBox.isSelected();

            if (model.isEmpty() || manufacturer.isEmpty() || category.isEmpty() || 
                mileageStr.isEmpty() || rateStr.isEmpty() || engineStr.isEmpty()) {
                showAlert("Validation Error", "Please fill in all fields.");
                return;
            }

            int mileage = Integer.parseInt(mileageStr);
            double dailyRate = Double.parseDouble(rateStr);
            double engineSize = Double.parseDouble(engineStr);

            Car car = new Car(0, model, manufacturer, mileage, dailyRate, available, category, engineSize);
            
            if (carService.addCar(car)) {
                showAlert("Success", "Car added successfully!");
                clearFields();
                loadCars();
            } else {
                showAlert("Error", "Failed to add car.");
            }

        } catch (NumberFormatException e) {
            showAlert("Input Error", "Please enter valid numeric values.");
        }
    }

    private void deleteCar() {
        Car selectedCar = carTable.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            showAlert("Selection Error", "Please select a car to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText(null);
        confirm.setContentText(String.format(
            "Are you sure you want to delete this car?\n\n" +
            "ID: %d\n" +
            "Model: %s\n" +
            "Manufacturer: %s",
            selectedCar.getId(), selectedCar.getModel(), selectedCar.getManufacturer()));
        
        if (confirm.showAndWait().get() == ButtonType.OK) {
            if (carService.deleteCar(selectedCar.getId())) {
                showAlert("Success", "Car deleted successfully!");
                loadCars();
                clearFields();
            } else {
                showAlert("Error", "Failed to delete car. The car may have existing bookings.");
            }
        }
    }

    private void clearFields() {
        modelField.clear();
        manufacturerField.clear();
        categoryField.clear();
        mileageField.clear();
        dailyRateField.clear();
        engineSizeField.clear();
        availableCheckBox.setSelected(true);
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
