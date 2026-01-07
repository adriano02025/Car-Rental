package org.adriano.gui;

import org.adriano.models.Booking;
import org.adriano.services.BookingService;
import org.adriano.services.InvoiceService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookingManagementPanel extends JFrame {
    private BookingService bookingService;
    private InvoiceService invoiceService;
    private JTable bookingTable;
    private DefaultTableModel tableModel;

    public BookingManagementPanel() {
        this.bookingService = new BookingService();
        this.invoiceService = new InvoiceService();
        initializeUI();
        loadBookings();
    }

    private void initializeUI() {
        setTitle("Booking Management - View Only");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Booking Management (View Only)", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "Customer ID", "Car ID", "Start Date", "End Date", "Total Cost", "Status", "Clerk ID"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookingTable = new JTable(tableModel);
        bookingTable.setRowHeight(25);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(bookingTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadBookings());
        buttonPanel.add(refreshButton);

        JButton cancelButton = new JButton("Cancel Selected Booking");
        cancelButton.setBackground(new Color(244, 67, 54));
        cancelButton.setForeground(Color.BLACK);
        cancelButton.addActionListener(e -> cancelBooking());
        buttonPanel.add(cancelButton);

        JButton generateInvoiceButton = new JButton("Generate Invoice");
        generateInvoiceButton.addActionListener(e -> generateInvoice());
        buttonPanel.add(generateInvoiceButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadBookings() {
        tableModel.setRowCount(0);
        List<Booking> bookings = bookingService.getAllBookings();
        for (Booking booking : bookings) {
            Object[] row = {
                booking.getId(),
                booking.getCustomerId(),
                booking.getCarId(),
                booking.getStartDate(),
                booking.getEndDate(),
                String.format("€%.2f", booking.getTotalCost()),
                booking.getStatus(),
                booking.getClerkId()
            };
            tableModel.addRow(row);
        }
    }

    private void cancelBooking() {
        int selectedRow = bookingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a booking to cancel.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int bookingId = (int) tableModel.getValueAt(selectedRow, 0);
        String status = (String) tableModel.getValueAt(selectedRow, 6);

        if (status.equals("CANCELLED")) {
            JOptionPane.showMessageDialog(this,
                    "This booking is already cancelled.",
                    "Already Cancelled",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel booking ID: " + bookingId + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (bookingService.cancelBooking(bookingId)) {
                JOptionPane.showMessageDialog(this,
                        "Booking cancelled successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                loadBookings();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to cancel booking.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void generateInvoice() {
        int selectedRow = bookingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a booking to generate invoice.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int bookingId = (int) tableModel.getValueAt(selectedRow, 0);
        Booking booking = bookingService.getBookingById(bookingId);

        if (booking != null) {
            int invoiceId = invoiceService.generateInvoice(bookingId, booking.getTotalCost());
            if (invoiceId > 0) {
                double vat = booking.getTotalCost() * 0.20;
                double total = booking.getTotalCost() + vat;
                
                String message = String.format(
                    "Invoice Generated Successfully!\n\n" +
                    "Invoice ID: %d\n" +
                    "Booking ID: %d\n" +
                    "Subtotal: €%.2f\n" +
                    "VAT (20%%): €%.2f\n" +
                    "Total: €%.2f",
                    invoiceId, bookingId, booking.getTotalCost(), vat, total
                );
                
                JOptionPane.showMessageDialog(this, message, "Invoice Generated", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to generate invoice.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
