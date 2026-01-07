package org.adriano.utils;

import com.google.gson.reflect.TypeToken;
import org.adriano.models.*;
import org.adriano.services.*;

import java.lang.reflect.Type;
import java.util.List;

public class BackupService {
    private FileHandler<Car> carFileHandler;
    private FileHandler<Customer> customerFileHandler;
    private FileHandler<Booking> bookingFileHandler;
    private FileHandler<Invoice> invoiceFileHandler;
    
    private CarService carService;
    private CustomerService customerService;
    private BookingService bookingService;
    private InvoiceService invoiceService;

    public BackupService() {
        this.carFileHandler = new FileHandler<>();
        this.customerFileHandler = new FileHandler<>();
        this.bookingFileHandler = new FileHandler<>();
        this.invoiceFileHandler = new FileHandler<>();
        
        this.carService = new CarService();
        this.customerService = new CustomerService();
        this.bookingService = new BookingService();
        this.invoiceService = new InvoiceService();
    }

    public void backupAllData() {
        System.out.println("Starting backup...");
        
        List<Car> cars = carService.getAllCars();
        carFileHandler.saveToFile(cars, "cars_backup.json");
        
        List<Customer> customers = customerService.getAllCustomers();
        customerFileHandler.saveToFile(customers, "customers_backup.json");
        
        List<Booking> bookings = bookingService.getAllBookings();
        bookingFileHandler.saveToFile(bookings, "bookings_backup.json");
        
        List<Invoice> invoices = invoiceService.getAllInvoices();
        invoiceFileHandler.saveToFile(invoices, "invoices_backup.json");
        
        System.out.println("Backup completed successfully!");
    }

    public void loadBackupData() {
        System.out.println("Loading backup data...");
        
        Type carListType = new TypeToken<List<Car>>(){}.getType();
        List<Car> cars = carFileHandler.loadFromFile("cars_backup.json", carListType);
        System.out.println("Loaded " + cars.size() + " cars from backup");
        
        Type customerListType = new TypeToken<List<Customer>>(){}.getType();
        List<Customer> customers = customerFileHandler.loadFromFile("customers_backup.json", customerListType);
        System.out.println("Loaded " + customers.size() + " customers from backup");
        
        Type bookingListType = new TypeToken<List<Booking>>(){}.getType();
        List<Booking> bookings = bookingFileHandler.loadFromFile("bookings_backup.json", bookingListType);
        System.out.println("Loaded " + bookings.size() + " bookings from backup");
        
        Type invoiceListType = new TypeToken<List<Invoice>>(){}.getType();
        List<Invoice> invoices = invoiceFileHandler.loadFromFile("invoices_backup.json", invoiceListType);
        System.out.println("Loaded " + invoices.size() + " invoices from backup");
        
        System.out.println("Backup data loaded successfully!");
    }
}
