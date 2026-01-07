package org.adriano.gui;

import org.adriano.auth.AuthenticationService;
import org.adriano.auth.SessionManager;
import org.adriano.models.Clerk;
import org.adriano.models.Customer;
import org.adriano.services.CustomerService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton loginButton;
    private AuthenticationService authService;
    private CustomerService customerService;

    public LoginFrame() {
        this.authService = new AuthenticationService();
        this.customerService = new CustomerService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Car Rental System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        
        JLabel roleLabel = new JLabel("Login as:");
        roleComboBox = new JComboBox<>(new String[]{"Customer", "Clerk"});
        roleComboBox.addActionListener(e -> updateUsernameLabel());
        
        JLabel usernameLabel = new JLabel("Email:");
        usernameField = new JTextField();
        
        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        formPanel.add(roleLabel);
        formPanel.add(roleComboBox);
        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(100, 30));
        loginButton.addActionListener(e -> performLogin());
        buttonPanel.add(loginButton);

        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(100, 30));
        registerButton.addActionListener(e -> goToRegister());
        buttonPanel.add(registerButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        passwordField.addActionListener(e -> performLogin());

        add(mainPanel);
    }

    private void updateUsernameLabel() {
        String role = (String) roleComboBox.getSelectedItem();
        Component[] components = ((JPanel) getContentPane().getComponent(0).getParent()).getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                if (panel.getComponentCount() >= 4) {
                    Component labelComp = panel.getComponent(2);
                    if (labelComp instanceof JLabel) {
                        JLabel label = (JLabel) labelComp;
                        if (role.equals("Customer")) {
                            label.setText("Email:");
                        } else {
                            label.setText("Username:");
                        }
                    }
                }
            }
        }
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both credentials.", 
                "Login Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (role.equals("Clerk")) {
            Clerk clerk = authService.login(username, password);
            if (clerk != null) {
                SessionManager.setCurrentClerk(clerk);
                JOptionPane.showMessageDialog(this, 
                    "Welcome, " + clerk.getName() + "!", 
                    "Login Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                this.dispose();
                SwingUtilities.invokeLater(() -> {
                    MainDashboard dashboard = new MainDashboard();
                    dashboard.setVisible(true);
                });
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Invalid username or password.", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        } else {
            Customer customer = customerService.loginCustomer(username, password);
            if (customer != null) {
                JOptionPane.showMessageDialog(this, 
                    "Welcome, " + customer.getName() + "!", 
                    "Login Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                this.dispose();
                SwingUtilities.invokeLater(() -> {
                    CustomerDashboard dashboard = new CustomerDashboard(customer);
                    dashboard.setVisible(true);
                });
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Invalid email or password.", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
            }
        }
    }

    private void goToRegister() {
        this.dispose();
        SwingUtilities.invokeLater(() -> {
            RegisterFrame registerFrame = new RegisterFrame();
            registerFrame.setVisible(true);
        });
    }
}
