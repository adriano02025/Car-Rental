package org.adriano.gui;

import org.adriano.auth.SessionManager;
import org.adriano.utils.BackupService;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private final BackupService backupService;

    public MainDashboard() {
        this.backupService = new BackupService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(52, 73, 94));

        JLabel titleLabel = new JLabel("Car Rental Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JLabel userLabel = new JLabel("Logged in as: " + SessionManager.getCurrentClerk().getName());
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        headerPanel.add(userLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton carManagementButton = createDashboardButton("Car Management", "Manage cars in the system");
        carManagementButton.addActionListener(e -> openCarManagement());

        JButton customerManagementButton = createDashboardButton("Customer Management", "Manage customer records");
        customerManagementButton.addActionListener(e -> openCustomerManagement());

        JButton bookingManagementButton = createDashboardButton("Booking Management", "Create and manage bookings");
        bookingManagementButton.addActionListener(e -> openBookingManagement());

        JButton invoiceManagementButton = createDashboardButton("Invoice Management", "View and manage invoices");
        invoiceManagementButton.addActionListener(e -> openInvoiceManagement());

        JButton backupButton = createDashboardButton("Backup Data", "Backup system data to files");
        backupButton.addActionListener(e -> performBackup());

        JButton logoutButton = createDashboardButton("Logout", "Exit the system");
        logoutButton.addActionListener(e -> logout());

        centerPanel.add(carManagementButton);
        centerPanel.add(customerManagementButton);
        centerPanel.add(bookingManagementButton);
        centerPanel.add(invoiceManagementButton);
        centerPanel.add(backupButton);
        centerPanel.add(logoutButton);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JButton createDashboardButton(String title, String description) {
        JButton button = new JButton("<html><center><b>" + title + "</b><br><small>" + description + "</small></center></html>");
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setPreferredSize(new Dimension(200, 100));
        button.setFocusPainted(false);
        return button;
    }

    private void openCarManagement() {
        CarManagementPanel carPanel = new CarManagementPanel();
        carPanel.setVisible(true);
    }

    private void openCustomerManagement() {
        CustomerManagementPanel customerPanel = new CustomerManagementPanel();
        customerPanel.setVisible(true);
    }

    private void openBookingManagement() {
        BookingManagementPanel bookingPanel = new BookingManagementPanel();
        bookingPanel.setVisible(true);
    }

    private void openInvoiceManagement() {
        InvoiceManagementPanel invoicePanel = new InvoiceManagementPanel();
        invoicePanel.setVisible(true);
    }

    private void performBackup() {
        int result = JOptionPane.showConfirmDialog(this,
                "Do you want to backup all data to files?",
                "Backup Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            backupService.backupAllData();
            JOptionPane.showMessageDialog(this,
                    "Backup completed successfully!",
                    "Backup Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            SessionManager.logout();
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            });
        }
    }
}
