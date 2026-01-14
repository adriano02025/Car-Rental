package org.adriano.gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.text.FontWeight;
import org.adriano.models.Customer;
import org.adriano.services.CustomerService;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CustomerManagementPanelFX extends Stage {
    private final CustomerService customerService;
    private TableView<Customer> customerTable;

    public CustomerManagementPanelFX() {
        this.customerService = new CustomerService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Customer Management - View Only");
        setWidth(1000);
        setHeight(600);
        
        BorderPane mainPane = new BorderPane();
        mainPane.setPadding(new Insets(10));
        
        // Title
        Label titleLabel = new Label("Customer Management (View Only)");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setAlignment(Pos.CENTER);
        
        // Customer Table
        TableColumn<Customer, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<Customer, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Customer, String> surnameColumn = new TableColumn<>("Surname");
        surnameColumn.setCellValueFactory(new PropertyValueFactory<>("surname"));
        
        TableColumn<Customer, String> genderColumn = new TableColumn<>("Gender");
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        
        TableColumn<Customer, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        
        TableColumn<Customer, String> phoneColumn = new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        
        TableColumn<Customer, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        
        customerTable = new TableView<>();
        customerTable.getColumns().addAll(idColumn, nameColumn, surnameColumn, 
            genderColumn, emailColumn, phoneColumn, addressColumn);
        customerTable.setEditable(false);
        customerTable.setRowFactory(tv -> {
            TableRow<Customer> row = new TableRow<>();
            row.setPrefHeight(25);
            return row;
        });
        
        // Layout
        VBox topPane = new VBox(10);
        topPane.setAlignment(Pos.CENTER);
        topPane.getChildren().add(titleLabel);
        
        mainPane.setTop(topPane);
        mainPane.setCenter(customerTable);
        
        Scene scene = new Scene(mainPane);
        setScene(scene);
        
        loadCustomers();
    }

    private void loadCustomers() {
        customerTable.setItems(FXCollections.observableArrayList(customerService.getAllCustomers()));
    }

    public void display() {
        show();
    }
}
