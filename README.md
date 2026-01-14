# Car Rental Management System

A comprehensive Java-based car rental management system with modern JavaFX GUI interface, PostgreSQL database integration, and complete business logic implementation.

## 🚗 Overview

This is a full-featured car rental management application designed for clerks to manage vehicles, customers, bookings, and invoices. The system demonstrates advanced OOP concepts, modern GUI design, and robust database operations.

## ✨ Features

### Modern JavaFX GUI
- **Modern Dashboard**: Card-based design with gradient headers and hover effects
- **Responsive Layout**: Clean, professional interface with intuitive navigation
- **Interactive Elements**: Smooth animations and visual feedback
- **Customer Portal**: Dedicated interface for customers to browse and book cars

### Core Business Functionality
- **Clerk Authentication**: Secure login system with session management
- **Car Management**: Add, view, search, and update vehicle inventory
- **Customer Management**: Register and manage customer information
- **Booking System**: Create, modify, and cancel bookings with real-time cost calculation
- **Invoice Generation**: Automatic invoice creation with 20% VAT calculation
- **Customer Self-Service**: Customers can browse available cars and make bookings independently

### Advanced Features
- **Real-time Search**: Dynamic car search by manufacturer, model, or category
- **Date Validation**: Intelligent booking date management
- **Cost Calculator**: Automatic rental cost calculation based on duration
- **Availability Management**: Real-time car availability tracking
- **Database Persistence**: PostgreSQL integration for reliable data storage

## 🏗️ Project Architecture

### Object-Oriented Programming (OOP) Implementation
- **Inheritance**: 
  - `Person` (abstract class) → `Clerk`, `Customer`
  - `Vehicle` (abstract class) → `Car`
- **Polymorphism**: Abstract methods implemented by subclasses
- **Abstract Classes**: `Person` and `Vehicle` serve as base classes
- **Encapsulation**: Private fields with controlled access via getters/setters

### Project Structure
```
CarRental/
├── src/main/java/org/adriano/
│   ├── models/                    # Data models and entities
│   │   ├── Person.java           # Abstract base class for people
│   │   ├── Clerk.java            # Clerk model (extends Person)
│   │   ├── Customer.java         # Customer model (extends Person)
│   │   ├── Vehicle.java          # Abstract base class for vehicles
│   │   ├── Car.java              # Car model (extends Vehicle)
│   │   ├── Booking.java          # Booking entity
│   │   └── Invoice.java          # Invoice entity
│   ├── auth/                     # Authentication and session management
│   │   ├── AuthenticationService.java
│   │   └── SessionManager.java
│   ├── database/                 # Database layer
│   │   ├── DatabaseConnection.java
│   │   └── DatabaseSetup.java
│   ├── services/                 # Business logic layer
│   │   ├── CarService.java       # Car management operations
│   │   ├── CustomerService.java   # Customer management operations
│   │   ├── BookingService.java    # Booking operations and calculations
│   │   └── InvoiceService.java    # Invoice generation
│   ├── gui/                      # JavaFX GUI components
│   │   ├── LoginFrameFX.java     # Login interface
│   │   ├── RegisterFrameFX.java   # Customer registration
│   │   ├── MainDashboardFX.java   # Clerk dashboard (modern design)
│   │   ├── CustomerDashboardFX.java # Customer portal
│   │   ├── CarManagementPanelFX.java
│   │   ├── CustomerManagementPanelFX.java
│   │   ├── BookingManagementPanelFX.java
│   │   └── InvoiceManagementPanelFX.java
│   └── Main.java                 # Application entry point
├── database_setup.sql            # Database schema and initial data
├── pom.xml                      # Maven configuration
├── run.sh                       # JavaFX run script
└── README.md                    # This file
```

## 🗄️ Database Configuration

### PostgreSQL Setup
- **Database**: PostgreSQL
- **URL**: `jdbc:postgresql://localhost:5432/postgres`
- **Default Credentials**: 
  - Username: `postgres`
  - Password: `adri1234`

### Database Schema
- **clerks**: Clerk accounts and authentication data
- **customers**: Customer information and contact details
- **cars**: Vehicle inventory with specifications
- **bookings**: Rental bookings with dates and costs
- **invoices**: Generated invoices with VAT calculations

## 🚀 Setup & Installation

### Prerequisites
- **Java 17** or higher
- **PostgreSQL** database server
- **Maven** for dependency management

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd CarRental
   ```

2. **Set up PostgreSQL database**
   - Ensure PostgreSQL is running on localhost:5432
   - Execute `database_setup.sql` to create tables and initial data
   - Update database credentials in `DatabaseConnection.java` if needed

3. **Build the project**
   ```bash
   mvn clean compile
   ```

4. **Run the application**
   
   **Option A: Using Maven (Recommended)**
   ```bash
   mvn javafx:run
   ```
   **Option C: Using the provided script**
   ```bash
   chmod +x run.sh
   ./run.sh
   ```

## 📖 User Guide

### Default Clerk Account
- **Username**: `admin`
- **Password**: `admin123`

### Clerk Dashboard Features

#### 🚙 Car Management
- Add new vehicles with detailed specifications
- View and search car inventory
- Update vehicle information
- Track availability status

#### 👥 Customer Management
- Register new customers
- View customer database
- Search customers by name, email, or phone
- Update customer information

#### 📅 Booking Management
- Create new bookings
- Manage rental periods
- Calculate costs automatically
- Generate invoices

#### 🧾 Invoice Management
- View all generated invoices
- Track payment status
- Display detailed cost breakdowns

### Customer Portal Features

#### Car Browsing
- View available cars with specifications
- Search vehicles by manufacturer or model
- Filter by availability

#### Booking Process
- Select rental dates
- Calculate estimated costs
- Complete booking with confirmation
- Receive invoice details

## 🛠️ Technical Implementation

### JavaFX Modern UI Design
- **Card-based Layout**: Modern card components with shadows and hover effects
- **Gradient Headers**: Beautiful color gradients for visual appeal
- **Responsive Design**: Adaptive layout for different screen sizes
- **Interactive Elements**: Smooth transitions and micro-interactions

### Business Logic Layer
- **Service Pattern**: Separation of concerns with dedicated service classes
- **Transaction Management**: Database operations with proper error handling
- **Validation Logic**: Input validation and business rule enforcement
- **Cost Calculations**: Dynamic pricing based on rental duration

### Database Layer
- **Connection Pooling**: Efficient database connection management
- **Prepared Statements**: SQL injection prevention
- **Schema Management**: Automated table creation and updates

## 📦 Dependencies

### Core Dependencies
```xml
<dependencies>
    <!-- JavaFX UI Framework -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>21.0.1</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>21.0.1</version>
    </dependency>
    
    <!-- Database Driver -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.7.7</version>
    </dependency>
</dependencies>
```

### Build Configuration
- **Java Version**: 17
- **JavaFX Version**: 21.0.1
- **Build Tool**: Maven 3.x
- **JavaFX Plugin**: javafx-maven-plugin for proper runtime configuration

## 🎯 Key Features Demonstrated

### Software Engineering Concepts
- **Layered Architecture**: Clear separation of GUI, business logic, and data layers
- **Design Patterns**: Service pattern, DAO pattern (implicit)
- **Error Handling**: Comprehensive exception management
- **Input Validation**: Client-side and server-side validation
- **Session Management**: Secure user session handling

### Modern Development Practices
- **Dependency Management**: Maven for project dependencies
- **Code Organization**: Package structure following Java conventions
- **Documentation**: Comprehensive code comments and README
- **Version Control**: Git-ready project structure

## 🔧 Troubleshooting

### Common Issues

#### JavaFX Runtime Components Missing
**Problem**: "JavaFX runtime components are missing" error
**Solution**: 
- Use the provided `run.sh` script
- Configure IntelliJ with proper VM options (see setup instructions)
- Run with `mvn javafx:run`


#### Compilation Errors
**Problem**: Maven compilation fails
**Solution**:
- Ensure Java 17+ is installed and configured
- Run `mvn clean compile` to rebuild
- Check for missing dependencies