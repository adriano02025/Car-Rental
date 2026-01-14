package org.adriano.gui;

import org.adriano.models.Customer;
import org.adriano.services.CustomerService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RegisterFrameFX extends Stage {
    private TextField nameField, surnameField, emailField, phoneField, addressField;
    private PasswordField passwordField, confirmPasswordField;
    private ComboBox<String> genderComboBox;
    private Button registerButton, loginButton;
    private CustomerService customerService;

    public RegisterFrameFX() {
        this.customerService = new CustomerService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Customer Registration");
        setWidth(450);
        setHeight(550);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Customer Registration");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Form Panel
        GridPane formPane = new GridPane();
        formPane.setHgap(10);
        formPane.setVgap(10);
        formPane.setAlignment(Pos.CENTER);
        
        // Form fields
        formPane.add(new Label("Name:"), 0, 0);
        nameField = new TextField();
        formPane.add(nameField, 1, 0);
        
        formPane.add(new Label("Surname:"), 0, 1);
        surnameField = new TextField();
        formPane.add(surnameField, 1, 1);
        
        formPane.add(new Label("Gender:"), 0, 2);
        genderComboBox = new ComboBox<>();
        genderComboBox.getItems().addAll("Male", "Female", "Other");
        genderComboBox.setValue("Male");
        formPane.add(genderComboBox, 1, 2);
        
        formPane.add(new Label("Email:"), 0, 3);
        emailField = new TextField();
        formPane.add(emailField, 1, 3);
        
        formPane.add(new Label("Phone:"), 0, 4);
        phoneField = new TextField();
        formPane.add(phoneField, 1, 4);
        
        formPane.add(new Label("Address:"), 0, 5);
        addressField = new TextField();
        formPane.add(addressField, 1, 5);
        
        formPane.add(new Label("Password:"), 0, 6);
        passwordField = new PasswordField();
        formPane.add(passwordField, 1, 6);
        
        formPane.add(new Label("Confirm Password:"), 0, 7);
        confirmPasswordField = new PasswordField();
        formPane.add(confirmPasswordField, 1, 7);
        
        // Buttons
        HBox buttonPane = new HBox(10);
        buttonPane.setAlignment(Pos.CENTER);
        
        registerButton = new Button("Register");
        registerButton.setPrefSize(120, 30);
        registerButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        registerButton.setOnAction(e -> performRegistration());
        
        loginButton = new Button("Login");
        loginButton.setPrefSize(120, 30);
        loginButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        loginButton.setOnAction(e -> goToLogin());
        
        buttonPane.getChildren().addAll(registerButton, loginButton);
        formPane.add(buttonPane, 0, 8, 2, 1);
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().add(titleLabel);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(formPane);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
    }

    private void performRegistration() {
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String gender = genderComboBox.getValue();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showAlert("Registration Error", "Please fill in all required fields (Name, Surname, Email, Password).");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert("Registration Error", "Passwords do not match.");
            return;
        }

        if (password.length() < 6) {
            showAlert("Registration Error", "Password must be at least 6 characters long.");
            return;
        }

        Customer customer = new Customer(0, name, surname, gender, email, phone, address);
        
        int customerId = customerService.addCustomerWithPassword(customer, password);

        if (customerId > 0) {
            showAlert("Success", "Registration successful! You can now login with your email.");
            goToLogin();
        } else {
            showAlert("Registration Error", "Registration failed. Email may already exist.");
        }
    }

    private void goToLogin() {
        close();
        LoginFrameFX loginFrame = new LoginFrameFX();
        loginFrame.show();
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
