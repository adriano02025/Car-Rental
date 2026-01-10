package org.adriano.gui;

import org.adriano.models.Booking;
import org.adriano.models.Car;
import org.adriano.models.Customer;
import org.adriano.services.BookingService;
import org.adriano.services.CarService;
import org.adriano.services.InvoiceService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class CustomerDashboard extends JFrame {
    private Customer customer;
    private CarService carService;
    private BookingService bookingService;
    private InvoiceService invoiceService;
    private JTable carTable;
    private DefaultTableModel tableModel;
    private JTextField searchField, startDateField, endDateField;
    private JLabel costLabel;

    public CustomerDashboard(Customer customer) {
        this.customer = customer;
        this.carService = new CarService();
        this.bookingService = new BookingService();
        this.invoiceService = new InvoiceService();
        initializeUI();
        loadAvailableCars();
    }

    private void initializeUI() {
        setTitle("Car Rental System - Customer Portal");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(52, 73, 94));

        JLabel titleLabel = new JLabel("Available Cars for Rent");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setBackground(new Color(52, 73, 94));
        JLabel userLabel = new JLabel("Welcome, " + customer.getName() + " " + customer.getSurname());
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userPanel.add(userLabel);

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> logout());
        userPanel.add(logoutButton);

        headerPanel.add(userPanel, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "Manufacturer", "Model", "Category", "Engine Size", "Mileage", "Daily Rate (€)", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        carTable = new JTable(tableModel);
        carTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        carTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(carTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bookingPanel = new JPanel(new BorderLayout(10, 10));
        bookingPanel.setBorder(BorderFactory.createTitledBorder("Book a Car"));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchCars());
        searchPanel.add(searchButton);
        JButton showAllButton = new JButton("Show All");
        showAllButton.addActionListener(e -> loadAvailableCars());
        searchPanel.add(showAllButton);
        bookingPanel.add(searchPanel, BorderLayout.NORTH);

        JPanel datePanel = new JPanel(new GridLayout(4, 2, 10, 10));
        datePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        datePanel.add(new JLabel("Start Date (YYYY-MM-DD):"));
        startDateField = new JTextField(LocalDate.now().toString());
        datePanel.add(startDateField);

        datePanel.add(new JLabel("End Date (YYYY-MM-DD):"));
        endDateField = new JTextField(LocalDate.now().plusDays(3).toString());
        datePanel.add(endDateField);

        datePanel.add(new JLabel("Estimated Cost:"));
        costLabel = new JLabel("€0.00");
        costLabel.setFont(new Font("Arial", Font.BOLD, 16));
        costLabel.setForeground(new Color(46, 125, 50));
        datePanel.add(costLabel);

        JButton calculateButton = new JButton("Calculate Cost");
        calculateButton.addActionListener(e -> calculateCost());
        datePanel.add(calculateButton);

        JButton bookButton = new JButton("Book Selected Car");
        bookButton.setBackground(new Color(76, 175, 80));
        bookButton.setForeground(Color.BLACK);
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.addActionListener(e -> bookCar());
        datePanel.add(bookButton);

        bookingPanel.add(datePanel, BorderLayout.CENTER);
        mainPanel.add(bookingPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadAvailableCars() {
        tableModel.setRowCount(0);
        List<Car> cars = carService.searchCars(null, null, null, null, true);
        for (Car car : cars) {
            Object[] row = {
                car.getId(),
                car.getManufacturer(),
                car.getModel(),
                car.getCategory(),
                car.getEngineSize() + "L",
                car.getMileage() + " km",
                String.format("%.2f", car.getDailyRate()),
                car.isAvailable() ? "Yes" : "No"
            };
            tableModel.addRow(row);
        }
    }

    private void searchCars() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadAvailableCars();
            return;
        }

        tableModel.setRowCount(0);
        List<Car> cars = carService.searchCars(null, null, searchTerm, null, true);
        for (Car car : cars) {
            Object[] row = {
                car.getId(),
                car.getManufacturer(),
                car.getModel(),
                car.getCategory(),
                car.getEngineSize() + "L",
                car.getMileage() + " km",
                String.format("%.2f", car.getDailyRate()),
                car.isAvailable() ? "Yes" : "No"
            };
            tableModel.addRow(row);
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No cars found matching your search.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void calculateCost() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a car first.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int carId = (int) tableModel.getValueAt(selectedRow, 0);
            LocalDate startDate = LocalDate.parse(startDateField.getText().trim());
            LocalDate endDate = LocalDate.parse(endDateField.getText().trim());

            if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
                JOptionPane.showMessageDialog(this,
                        "End date must be after start date.",
                        "Date Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double cost = bookingService.calculateBookingCost(carId, startDate, endDate);
            costLabel.setText(String.format("€%.2f", cost));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error calculating cost: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bookCar() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a car to book.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int carId = (int) tableModel.getValueAt(selectedRow, 0);
            String manufacturer = (String) tableModel.getValueAt(selectedRow, 1);
            String model = (String) tableModel.getValueAt(selectedRow, 2);
            LocalDate startDate = LocalDate.parse(startDateField.getText().trim());
            LocalDate endDate = LocalDate.parse(endDateField.getText().trim());

            if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
                JOptionPane.showMessageDialog(this,
                        "End date must be after start date.",
                        "Date Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double totalCost = bookingService.calculateBookingCost(carId, startDate, endDate);

            int confirm = JOptionPane.showConfirmDialog(this,
                    String.format("Confirm booking:\n\nCar: %s %s\nStart: %s\nEnd: %s\nTotal Cost: €%.2f\n\nProceed?",
                            manufacturer, model, startDate, endDate, totalCost),
                    "Confirm Booking",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                Booking booking = new Booking(0, customer.getId(), carId, startDate, endDate, totalCost, "ACTIVE", 1);
                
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
                    
                    JOptionPane.showMessageDialog(this, message, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
                    
                    loadAvailableCars();
                    costLabel.setText("€0.00");
                    startDateField.setText(LocalDate.now().toString());
                    endDateField.setText(LocalDate.now().plusDays(3).toString());
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to create booking. Please try again.",
                            "Booking Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error creating booking: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            });
        }
    }
}
