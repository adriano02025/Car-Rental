package org.adriano.gui;

import org.adriano.models.Invoice;
import org.adriano.services.InvoiceService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class InvoiceManagementPanelFX extends Stage {
    private InvoiceService invoiceService;
    private TableView<Invoice> invoiceTable;

    public InvoiceManagementPanelFX() {
        this.invoiceService = new InvoiceService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Invoice Management");
        setWidth(1000);
        setHeight(600);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Title
        Label titleLabel = new Label("Invoice Management");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Invoice Table
        TableColumn<Invoice, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Invoice, Integer> bookingIdColumn = new TableColumn<>("Booking ID");
        bookingIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        
        TableColumn<Invoice, String> issueDateColumn = new TableColumn<>("Issue Date");
        issueDateColumn.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
        
        TableColumn<Invoice, String> subtotalColumn = new TableColumn<>("Subtotal");
        subtotalColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty("€" + String.format("%.2f", cellData.getValue().getSubtotal())));
        
        TableColumn<Invoice, String> vatColumn = new TableColumn<>("VAT (20%)");
        vatColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty("€" + String.format("%.2f", cellData.getValue().getVat())));
        
        TableColumn<Invoice, String> totalColumn = new TableColumn<>("Total");
        totalColumn.setCellValueFactory(cellData -> 
            new SimpleStringProperty("€" + String.format("%.2f", cellData.getValue().getTotal())));
        
        invoiceTable = new TableView<>();
        invoiceTable.getColumns().addAll(idColumn, bookingIdColumn, issueDateColumn, 
            subtotalColumn, vatColumn, totalColumn);
        invoiceTable.setEditable(false);
        invoiceTable.setRowFactory(tv -> {
            TableRow<Invoice> row = new TableRow<>();
            row.setPrefHeight(25);
            return row;
        });
        
        // Refresh Button
        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> loadInvoices());
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().addAll(titleLabel, refreshButton);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(invoiceTable);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
        
        loadInvoices();
    }

    private void loadInvoices() {
        invoiceTable.setItems(FXCollections.observableArrayList(invoiceService.getAllInvoices()));
    }

    public void display() {
        show();
    }
}
