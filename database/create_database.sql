-- Create database
CREATE DATABASE IF NOT EXISTS vehicle_management;
USE vehicle_management;

-- Create vehicles table
CREATE TABLE IF NOT EXISTS vehicles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    vehicle_id VARCHAR(50) UNIQUE NOT NULL,
    vehicle_name VARCHAR(100) NOT NULL,
    vehicle_type VARCHAR(50) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    year INT NOT NULL,
    color VARCHAR(30) NOT NULL,
    registration_number VARCHAR(50) UNIQUE NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'Available',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO vehicles (vehicle_id, vehicle_name, vehicle_type, brand, model, year, color, registration_number, price) VALUES
('V001', 'City Sedan', 'Car', 'Honda', 'City', 2022, 'White', 'ABC123', 25000.00),
('V002', 'Adventure SUV', 'SUV', 'Toyota', 'Fortuner', 2023, 'Black', 'XYZ789', 45000.00),
('V003', 'Sports Bike', 'Motorcycle', 'Yamaha', 'R15', 2023, 'Blue', 'MNO456', 5000.00);

-- Create a user for the application (optional but recommended)
CREATE USER IF NOT EXISTS 'vehicle_user'@'localhost' IDENTIFIED BY 'vehicle123';
GRANT ALL PRIVILEGES ON vehicle_management.* TO 'vehicle_user'@'localhost';
FLUSH PRIVILEGES;