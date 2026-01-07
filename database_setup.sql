-- Car Rental Management System Database Setup
-- PostgreSQL Database Schema

-- Drop existing tables if they exist (optional - uncomment if needed)
-- DROP TABLE IF EXISTS invoices CASCADE;
-- DROP TABLE IF EXISTS bookings CASCADE;
-- DROP TABLE IF EXISTS cars CASCADE;
-- DROP TABLE IF EXISTS customers CASCADE;
-- DROP TABLE IF EXISTS clerks CASCADE;

-- Create clerks table
CREATE TABLE IF NOT EXISTS clerks (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    gender VARCHAR(20),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Create customers table
CREATE TABLE IF NOT EXISTS customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    gender VARCHAR(20),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    address VARCHAR(255)
);

-- Create cars table
CREATE TABLE IF NOT EXISTS cars (
    id SERIAL PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    mileage INTEGER,
    daily_rate DECIMAL(10,2) NOT NULL,
    engine_size DECIMAL(6,2),
    available BOOLEAN DEFAULT true
);

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id SERIAL PRIMARY KEY,
    customer_id INTEGER REFERENCES customers(id),
    car_id INTEGER REFERENCES cars(id),
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    total_cost DECIMAL(10,2),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    clerk_id INTEGER REFERENCES clerks(id)
);

-- Create invoices table
CREATE TABLE IF NOT EXISTS invoices (
    id SERIAL PRIMARY KEY,
    booking_id INTEGER REFERENCES bookings(id),
    subtotal DECIMAL(10,2) NOT NULL,
    vat DECIMAL(10,2) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert default admin clerk
INSERT INTO clerks (name, surname, gender, email, phone, username, password)
VALUES ('Admin', 'User', 'Other', 'admin@carrental.com', '1234567890', 'admin', 'admin123')
ON CONFLICT (username) DO NOTHING;

-- Insert sample data (optional)

-- Sample cars
INSERT INTO cars (model, manufacturer, category, mileage, daily_rate, engine_size, available)
VALUES 
    ('Civic', 'Honda', 'Sedan', 25000, 45.00, 2.0, true),
    ('Corolla', 'Toyota', 'Sedan', 30000, 42.00, 1.8, true),
    ('Model 3', 'Tesla', 'Electric', 15000, 85.00, 0.0, true),
    ('X5', 'BMW', 'SUV', 20000, 95.00, 3.0, true),
    ('Golf', 'Volkswagen', 'Hatchback', 35000, 38.00, 1.6, true)
ON CONFLICT DO NOTHING;

-- Sample customers
INSERT INTO customers (name, surname, gender, email, phone, address)
VALUES 
    ('John', 'Doe', 'Male', 'john.doe@email.com', '555-0101', '123 Main St, City'),
    ('Jane', 'Smith', 'Female', 'jane.smith@email.com', '555-0102', '456 Oak Ave, Town'),
    ('Michael', 'Johnson', 'Male', 'michael.j@email.com', '555-0103', '789 Pine Rd, Village')
ON CONFLICT DO NOTHING;

-- Display success message
SELECT 'Database setup completed successfully!' AS message;
