package org.adriano.gui;

import org.adriano.models.Car;
import org.adriano.services.CarService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CarManagementPanel extends JFrame {
    private CarService carService;
    private JTable carTable;
    private DefaultTableModel tableModel;
    private JTextField modelField, manufacturerField, categoryField, mileageField, dailyRateField, engineSizeField;
    private JCheckBox availableCheckBox;

    public CarManagementPanel() {
        this.carService = new CarService();
        initializeUI();
        loadCars();
    }

    private void initializeUI() {
        setTitle("Car Management");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Car Management", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "Model", "Manufacturer", "Category", "Mileage", "Daily Rate", "Engine Size", "Available"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        carTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(carTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Car"));
        formPanel.setPreferredSize(new Dimension(230, 0));

        formPanel.add(new JLabel("Model:"));
        modelField = new JTextField();
        formPanel.add(modelField);

        formPanel.add(new JLabel("Manufacturer:"));
        manufacturerField = new JTextField();
        formPanel.add(manufacturerField);

        formPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Mileage:"));
        mileageField = new JTextField();
        formPanel.add(mileageField);

        formPanel.add(new JLabel("Daily Rate:"));
        dailyRateField = new JTextField();
        formPanel.add(dailyRateField);

        formPanel.add(new JLabel("Engine Size:"));
        engineSizeField = new JTextField();
        formPanel.add(engineSizeField);

        formPanel.add(new JLabel("Available:"));
        availableCheckBox = new JCheckBox();
        availableCheckBox.setSelected(true);
        formPanel.add(availableCheckBox);

        // Button panel for horizontal layout
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        JButton addButton = new JButton("Add Car");
        addButton.addActionListener(e -> addCar());
        buttonPanel.add(addButton);

        JButton deleteButton = new JButton("Delete Selected Car");
        deleteButton.setBackground(new Color(244, 67, 54));
        deleteButton.setForeground(Color.BLACK);
        deleteButton.addActionListener(e -> deleteCar());
        buttonPanel.add(deleteButton);

        formPanel.add(buttonPanel);
        formPanel.add(new JLabel("")); // Empty label to balance the grid

        mainPanel.add(formPanel, BorderLayout.EAST);

        add(mainPanel);
    }

    private void loadCars() {
        tableModel.setRowCount(0);
        List<Car> cars = carService.getAllCars();
        for (Car car : cars) {
            Object[] row = {
                car.getId(),
                car.getModel(),
                car.getManufacturer(),
                car.getCategory(),
                car.getMileage(),
                String.format("%.2f", car.getDailyRate()),
                car.getEngineSize(),
                car.isAvailable() ? "Yes" : "No"
            };
            tableModel.addRow(row);
        }
    }

    private void addCar() {
        try {
            String model = modelField.getText().trim();
            String manufacturer = manufacturerField.getText().trim();
            String category = categoryField.getText().trim();
            int mileage = Integer.parseInt(mileageField.getText().trim());
            double dailyRate = Double.parseDouble(dailyRateField.getText().trim());
            double engineSize = Double.parseDouble(engineSizeField.getText().trim());
            boolean available = availableCheckBox.isSelected();

            if (model.isEmpty() || manufacturer.isEmpty() || category.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all required fields.",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Car car = new Car(0, model, manufacturer, mileage, dailyRate, available, category, engineSize);
            
            if (carService.addCar(car)) {
                JOptionPane.showMessageDialog(this,
                        "Car added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                loadCars();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add car.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCar() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a car to delete.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int carId = (int) tableModel.getValueAt(selectedRow, 0);
        String model = (String) tableModel.getValueAt(selectedRow, 1);
        String manufacturer = (String) tableModel.getValueAt(selectedRow, 2);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this car?\n\n" +
                "ID: " + carId + "\n" +
                "Model: " + model + "\n" +
                "Manufacturer: " + manufacturer,
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (carService.deleteCar(carId)) {
                JOptionPane.showMessageDialog(this,
                        "Car deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                loadCars();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to delete car. The car may have existing bookings.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearFields() {
        modelField.setText("");
        manufacturerField.setText("");
        categoryField.setText("");
        mileageField.setText("");
        dailyRateField.setText("");
        engineSizeField.setText("");
        availableCheckBox.setSelected(true);
    }
}
