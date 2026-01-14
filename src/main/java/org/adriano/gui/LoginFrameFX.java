package org.adriano.gui;

import javafx.scene.text.FontWeight;
import org.adriano.auth.AuthenticationService;
import org.adriano.auth.SessionManager;
import org.adriano.models.Clerk;
import org.adriano.models.Customer;
import org.adriano.services.CustomerService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import static org.adriano.auth.SessionManager.logout;

public class LoginFrameFX extends Stage {
    private TextField usernameField;
    private PasswordField passwordField;
    private ComboBox<String> roleComboBox;
    private Button loginButton;
    private Button registerButton;
    private Button logoutButton;
    private AuthenticationService authService;
    private CustomerService customerService;

    public LoginFrameFX() {
        this.authService = new AuthenticationService();
        this.customerService = new CustomerService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Login");
        setWidth(400);
        setHeight(300);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Car Rental System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Form Panel
        GridPane formPane = new GridPane();
        formPane.setHgap(10);
        formPane.setVgap(10);
        formPane.setAlignment(Pos.CENTER);
        
        // Role selection
        formPane.add(new Label("Login as:"), 0, 0);
        roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll("Customer", "Clerk");
        roleComboBox.setValue("Customer");
        roleComboBox.setOnAction(e -> updateUsernameLabel());
        formPane.add(roleComboBox, 1, 0);
        
        // Username/Email field
        usernameLabel = new Label("Email:");
        formPane.add(usernameLabel, 0, 1);
        usernameField = new TextField();
        formPane.add(usernameField, 1, 1);
        
        // Password field
        formPane.add(new Label("Password:"), 0, 2);
        passwordField = new PasswordField();
        formPane.add(passwordField, 1, 2);
        
        // Buttons
        HBox buttonPane = new HBox(10);
        buttonPane.setAlignment(Pos.CENTER);
        
        loginButton = new Button("Login");
        loginButton.setPrefSize(100, 30);
        loginButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        loginButton.setOnAction(e -> performLogin());
        
        registerButton = new Button("Register");
        registerButton.setPrefSize(100, 30);
        registerButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        registerButton.setOnAction(e -> goToRegister());
        
        logoutButton = new Button("Logout");
        logoutButton.setPrefSize(100, 30);
        logoutButton.setStyle("-fx-background-color: #F44336; -fx-text-fill: white;");
        logoutButton.setOnAction(e -> logout());
        
        buttonPane.getChildren().addAll(loginButton, registerButton, logoutButton);
        formPane.add(buttonPane, 0, 3, 2, 1);
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().add(titleLabel);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(formPane);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
    }
    
    private Label usernameLabel;
    
    private void updateUsernameLabel() {
        String role = roleComboBox.getValue();
        if (role.equals("Customer")) {
            usernameLabel.setText("Email:");
        } else {
            usernameLabel.setText("Username:");
        }
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleComboBox.getValue();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Login Error", "Please enter both credentials.");
            return;
        }

        if (role.equals("Clerk")) {
            Clerk clerk = authService.login(username, password);
            if (clerk != null) {
                SessionManager.setCurrentClerk(clerk);
                showAlert("Login Successful", "Welcome, " + clerk.getName() + "!");
                openMainDashboard();
            } else {
                showAlert("Login Failed", "Invalid username or password.");
                passwordField.clear();
            }
        } else {
            Customer customer = customerService.loginCustomer(username, password);
            if (customer != null) {
                showAlert("Login Successful", "Welcome, " + customer.getName() + "!");
                openCustomerDashboard(customer);
            } else {
                showAlert("Login Failed", "Invalid email or password.");
                passwordField.clear();
            }
        }
    }
    
    private void goToRegister() {
        close();
        RegisterFrameFX registerFrame = new RegisterFrameFX();
        registerFrame.display();
    }
    
    private void openMainDashboard() {
        close();
        MainDashboardFX dashboard = new MainDashboardFX();
        dashboard.start(new Stage());
    }
    
    private void openCustomerDashboard(Customer customer) {
        close();
        CustomerDashboardFX dashboard = new CustomerDashboardFX(customer);
        dashboard.start(new Stage());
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
