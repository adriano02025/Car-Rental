# Car Rental Management System

A comprehensive Java-based car rental management system with GUI interface, database integration, and file handling capabilities.

## Features

### Object-Oriented Programming (OOP) Mechanisms
- **Inheritance**: `Person` (abstract class) → `Clerk`, `Customer`; `Vehicle` (abstract class) → `Car`
- **Polymorphism**: Abstract methods `getRole()` and `getVehicleType()` implemented by subclasses
- **Abstract Classes**: `Person` and `Vehicle` serve as base classes
- **Interfaces**: `Serializable` interface for file handling
- **Encapsulation**: Private fields with public getters/setters

### Core Functionality
- **Clerk Authentication**: Secure login system for clerks
- **Car Management**: Add, view, search, and update car inventory
- **Customer Management**: Register and manage customer information
- **Booking System**: Create, modify, and cancel bookings with date validation
- **Invoice Generation**: Automatic calculation with 20% VAT
- **File Handling**: JSON-based backup and restore functionality
- **Database Persistence**: PostgreSQL integration for data storage

## Project Structure

```
CarRental/
├── src/main/java/org/adriano/
│   ├── models/              # Data models
│   │   ├── Person.java      # Abstract base class
│   │   ├── Clerk.java       # Clerk model (extends Person)
│   │   ├── Customer.java    # Customer model (extends Person)
│   │   ├── Vehicle.java     # Abstract base class
│   │   ├── Car.java         # Car model (extends Vehicle)
│   │   ├── Booking.java     # Booking model
│   │   └── Invoice.java     # Invoice model
│   ├── auth/                # Authentication system
│   │   ├── AuthenticationService.java
│   │   └── SessionManager.java
│   ├── database/            # Database management
│   │   ├── DatabaseConnection.java
│   │   └── DatabaseSetup.java
│   ├── services/            # Business logic
│   │   ├── CarService.java
│   │   ├── CustomerService.java
│   │   ├── BookingService.java
│   │   └── InvoiceService.java
│   ├── utils/               # Utility classes
│   │   ├── FileHandler.java
│   │   ├── BackupService.java
│   │   ├── LocalDateAdapter.java
│   │   └── LocalDateTimeAdapter.java
│   ├── gui/                 # Graphical User Interface
│   │   ├── LoginFrame.java
│   │   ├── MainDashboard.java
│   │   ├── CarManagementPanel.java
│   │   ├── CustomerManagementPanel.java
│   │   ├── BookingManagementPanel.java
│   │   └── InvoiceManagementPanel.java
│   └── Main.java            # Application entry point
└── data/                    # Backup files (created at runtime)
```

## Database Configuration

The system uses PostgreSQL with the following configuration:
- **URL**: `jdbc:postgresql://localhost:5432/postgres`
- **Username**: `postgres`
- **Password**: `adri1234`

### Database Tables
- `clerks`: Store clerk information and credentials
- `customers`: Store customer details
- `cars`: Store car inventory with specifications
- `bookings`: Store rental bookings
- `invoices`: Store generated invoices

## Setup Instructions

### Prerequisites
- Java 17 or higher
- PostgreSQL database server
- Maven

### Installation Steps

1. **Clone or download the project**

2. **Start PostgreSQL server**
   ```bash
   # Make sure PostgreSQL is running on localhost:5432
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn exec:java -Dexec.mainClass="org.adriano.Main"
   ```
   Or run the `Main.java` class from your IDE.

## Usage

### Default Login Credentials
- **Username**: `admin`
- **Password**: `admin123`

### Main Features

#### 1. Car Management
- Add new cars with details (model, manufacturer, category, mileage, daily rate, engine size)
- View all cars in inventory
- Track availability status

#### 2. Customer Management
- Register new customers with personal details
- View customer list
- Search customers by name, email, or phone

#### 3. Booking Management
- Create new bookings by selecting customer and available car
- Set rental period with start and end dates
- Automatic cost calculation based on daily rate and rental duration
- Generate invoices for bookings

#### 4. Invoice Management
- View all generated invoices
- Automatic VAT calculation (20%)
- Display subtotal, VAT, and total amounts

#### 5. Data Backup
- Export all data to JSON files in the `data/` directory
- Backup includes cars, customers, bookings, and invoices

## Technical Details

### OOP Concepts Demonstrated
- **Inheritance**: Multi-level class hierarchy
- **Polymorphism**: Method overriding in subclasses
- **Abstraction**: Abstract classes and methods
- **Encapsulation**: Private fields with controlled access
- **Interfaces**: Serializable for file operations

### File Handling
- Uses Gson library for JSON serialization/deserialization
- Custom type adapters for LocalDate and LocalDateTime
- Automatic directory creation for backup files
- Persistent storage beyond program execution

### GUI Components
- Swing-based graphical interface
- Multiple panels for different functionalities
- Table views for data display
- Form inputs with validation
- Modal dialogs for confirmations and messages

## Dependencies

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.6.0</version>
</dependency>
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

## Future Enhancements
- Password encryption for clerk accounts
- Advanced search filters for cars
- Booking history and reports
- Email notifications for bookings
- Payment processing integration
- Multi-language support

## License
This project is created for educational purposes as a university Java project.
