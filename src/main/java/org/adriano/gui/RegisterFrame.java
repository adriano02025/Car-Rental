package org.adriano.gui;

import org.adriano.services.CustomerService;
import org.adriano.models.Customer;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField nameField, surnameField, emailField, phoneField, addressField;
    private JPasswordField passwordField, confirmPasswordField;
    private JComboBox<String> genderComboBox;
    private JButton registerButton, loginButton;
    private CustomerService customerService;

    public RegisterFrame() {
        this.customerService = new CustomerService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Customer Registration");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Customer Registration", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 10, 10));
        
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        
        JLabel surnameLabel = new JLabel("Surname:");
        surnameField = new JTextField();
        
        JLabel genderLabel = new JLabel("Gender:");
        genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        
        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField();
        
        JLabel phoneLabel = new JLabel("Phone:");
        phoneField = new JTextField();
        
        JLabel addressLabel = new JLabel("Address:");
        addressField = new JTextField();
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();
        
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordField = new JPasswordField();

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(surnameLabel);
        formPanel.add(surnameField);
        formPanel.add(genderLabel);
        formPanel.add(genderComboBox);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(phoneLabel);
        formPanel.add(phoneField);
        formPanel.add(addressLabel);
        formPanel.add(addressField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(confirmPasswordLabel);
        formPanel.add(confirmPasswordField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(120, 30));
        registerButton.addActionListener(e -> performRegistration());
        
        loginButton = new JButton("Go to Login");
        loginButton.setPreferredSize(new Dimension(120, 30));
        loginButton.addActionListener(e -> goToLogin());
        
        buttonPanel.add(registerButton);
        buttonPanel.add(loginButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void performRegistration() {
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String gender = (String) genderComboBox.getSelectedItem();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill in all required fields (Name, Surname, Email, Password).", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, 
                "Passwords do not match.", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, 
                "Password must be at least 6 characters long.", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer customer = new Customer(0, name, surname, gender, email, phone, address);
        
        int customerId = customerService.addCustomerWithPassword(customer, password);

        if (customerId > 0) {
            JOptionPane.showMessageDialog(this, 
                "Registration successful! You can now login with your email.", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            goToLogin();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Registration failed. Email may already exist.", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void goToLogin() {
        this.dispose();
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
