package org.adriano.gui;

import org.adriano.models.Invoice;
import org.adriano.services.InvoiceService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class InvoiceManagementPanel extends JFrame {
    private InvoiceService invoiceService;
    private JTable invoiceTable;
    private DefaultTableModel tableModel;

    public InvoiceManagementPanel() {
        this.invoiceService = new InvoiceService();
        initializeUI();
        loadInvoices();
    }

    private void initializeUI() {
        setTitle("Invoice Management");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Invoice Management", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {"Invoice ID", "Booking ID", "Subtotal", "VAT (20%)", "Total", "Issue Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        invoiceTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(invoiceTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadInvoices());
        buttonPanel.add(refreshButton);

        JButton viewDetailsButton = new JButton("View Details");
        viewDetailsButton.addActionListener(e -> viewInvoiceDetails());
        buttonPanel.add(viewDetailsButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadInvoices() {
        tableModel.setRowCount(0);
        List<Invoice> invoices = invoiceService.getAllInvoices();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (Invoice invoice : invoices) {
            Object[] row = {
                invoice.getId(),
                invoice.getBookingId(),
                String.format("€%.2f", invoice.getSubtotal()),
                String.format("€%.2f", invoice.getVat()),
                String.format("€%.2f", invoice.getTotal()),
                invoice.getIssueDate().format(formatter)
            };
            tableModel.addRow(row);
        }
    }

    private void viewInvoiceDetails() {
        int selectedRow = invoiceTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an invoice to view details.",
                    "Selection Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int invoiceId = (int) tableModel.getValueAt(selectedRow, 0);
        int bookingId = (int) tableModel.getValueAt(selectedRow, 1);
        String subtotal = (String) tableModel.getValueAt(selectedRow, 2);
        String vat = (String) tableModel.getValueAt(selectedRow, 3);
        String total = (String) tableModel.getValueAt(selectedRow, 4);
        String issueDate = (String) tableModel.getValueAt(selectedRow, 5);

        String message = String.format(
            "INVOICE DETAILS\n\n" +
            "Invoice ID: %d\n" +
            "Booking ID: %d\n" +
            "Issue Date: %s\n\n" +
            "Subtotal: %s\n" +
            "VAT (20%%): %s\n" +
            "-------------------\n" +
            "Total: %s",
            invoiceId, bookingId, issueDate, subtotal, vat, total
        );

        JOptionPane.showMessageDialog(this, message, "Invoice Details", JOptionPane.INFORMATION_MESSAGE);
    }
}
