# Vehicle Management System

A desktop-based Vehicle Management System built with Java AWT that provides comprehensive vehicle inventory management capabilities with MySQL database integration and in-memory fallback support.

## Features

### Core Functionality
- **Add Vehicle**: Register new vehicles with complete details
- **Update Vehicle**: Modify existing vehicle information
- **Delete Vehicle**: Remove vehicles from the system
- **View All Vehicles**: Display complete vehicle inventory in tabular format
- **Search Vehicles**: Search vehicles by ID, name, brand, model, or registration number
- **Data Validation**: Input validation for all fields including year and price constraints

### Database Features
- **MySQL Integration**: Full MySQL database support with JDBC
- **In-Memory Fallback**: Automatic fallback to in-memory storage when database is unavailable
- **Data Persistence**: Permanent storage with MySQL, temporary storage with memory fallback
- **Duplicate Prevention**: Ensures unique vehicle IDs and registration numbers

### User Interface
- **Intuitive GUI**: Clean and organized AWT-based interface
- **Color-Coded Buttons**: Visual distinction for different operations
- **Real-time Display**: Immediate feedback and data updates
- **Error Handling**: User-friendly error messages and validation

## System Requirements

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher
- **MySQL Server**: Version 5.7 or higher (optional - system works with in-memory fallback)
- **MySQL Connector/J**: JDBC driver for MySQL connectivity

### Hardware Requirements
- **RAM**: Minimum 512MB, Recommended 1GB or more
- **Storage**: 50MB free disk space
- **Display**: 1024x768 resolution minimum

## Installation & Setup

### 1. Database Setup (Optional but Recommended)

#### MySQL Installation
If you want to use MySQL for permanent data storage:

1. Install MySQL Server on your system
2. Start MySQL service
3. Execute the provided SQL script:

```sql
-- Run the database setup script
mysql -u root -p < database/create_database.sql
```

#### Database Configuration
The system connects to MySQL with these default settings:
- **Database**: `vehicle_management`
- **URL**: `jdbc:mysql://localhost:3306/vehicle_management`
- **Username**: `root`
- **Password**: `2007` (configurable in `DatabaseConnection.java`)

*Note: The system includes an alternative user configuration with username `vehicle_user` and password `vehicle123`.*

### 2. Application Setup

#### Compile the Application
```bash
# Navigate to the project directory
cd "VehicleManagementSystem"

# Compile all Java files
javac -cp "lib/mysql-connector-j-8.0.33/mysql-connector-j-8.0.33.jar" -d out src/*.java
```

#### Run the Application
```bash
# Execute the main class
java -cp "out;lib/mysql-connector-j-8.0.33/mysql-connector-j-8.0.33.jar" VehicleManagementSystem
```

## Project Structure

```
VehicleManagementSystem/
├── src/                          # Source code directory
│   ├── VehicleManagementSystem.java  # Main GUI application
│   ├── Vehicle.java                 # Vehicle entity class
│   ├── VehicleDAO.java              # Data Access Object
│   └── DatabaseConnection.java      # Database connection handler
├── database/                     # Database scripts
│   └── create_database.sql       # Database setup script
├── lib/                          # External libraries
│   └── mysql-connector-j-8.0.33/ # MySQL JDBC driver
├── out/                          # Compiled classes directory
└── README.md                     # This documentation file
```

## Usage Guide

### Adding a Vehicle
1. Fill in all vehicle details in the input fields
2. Click "Add Vehicle" button
3. Success message confirms addition
4. Vehicle appears in the display area

### Updating a Vehicle
1. Enter the Vehicle ID of the vehicle to update
2. Modify the desired fields
3. Click "Update Vehicle" button
4. System updates the vehicle information

### Deleting a Vehicle
1. Enter the Vehicle ID of the vehicle to delete
2. Click "Delete Vehicle" button
3. Confirmation message appears upon successful deletion

### Searching Vehicles
1. Enter search keyword in the Search field
2. Click "Search" button or press Enter
3. Results display vehicles matching the keyword in:
   - Vehicle ID
   - Vehicle Name
   - Brand
   - Model
   - Registration Number

### Data Validation
The system validates:
- **All fields are required**: No empty fields allowed
- **Year validation**: Must be between 1900 and 2030
- **Price validation**: Must be a positive number
- **Unique constraints**: Vehicle ID and Registration Number must be unique

## Technical Implementation

### Architecture
- **3-Tier Architecture**: Presentation (GUI) → Business (DAO) → Data (Database/Memory)
- **Design Pattern**: Data Access Object (DAO) pattern
- **Error Handling**: Graceful degradation with in-memory fallback

### Key Components

#### Vehicle Class
- Entity class representing vehicle data
- Contains all vehicle attributes with getters/setters
- Implements toString() for debugging

#### VehicleDAO Class
- Handles all database operations
- Implements in-memory fallback mechanism
- Provides CRUD operations and search functionality

#### DatabaseConnection Class
- Manages MySQL database connections
- Handles connection errors gracefully
- Returns null connection when DB unavailable

#### VehicleManagementSystem Class
- Main GUI application using Java AWT
- Event-driven architecture with action listeners
- Responsive layout with proper component organization

### Database Schema

```sql
CREATE TABLE vehicles (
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
```

## Troubleshooting

### Common Issues

#### Database Connection Failed
- **Solution**: The system automatically falls back to in-memory storage
- **Check**: MySQL server is running
- **Verify**: Database credentials in `DatabaseConnection.java`

#### Compilation Errors
- **Issue**: Missing MySQL connector in classpath
- **Solution**: Ensure the MySQL JAR file is in the lib directory and included in classpath

#### GUI Display Issues
- **Check**: Java AWT compatibility with your system
- **Verify**: Display resolution meets minimum requirements

#### Data Not Persisting
- **Cause**: Using in-memory fallback instead of MySQL
- **Solution**: Set up MySQL database properly

## Development Notes

### Extensibility
- Easy to add new vehicle attributes
- Simple to integrate with other databases
- Modular design allows UI enhancements
- DAO pattern supports business logic expansion

### Security Considerations
- Password stored in configuration file (should be externalized for production)
- Basic input validation implemented
- SQL injection prevention through prepared statements

### Performance
- In-memory operations for faster access when DB unavailable
- Efficient database queries with proper indexing
- Lazy loading of vehicle data

## License

This project is developed for educational purposes. Feel free to modify and distribute according to your needs.

## Contact

For issues, questions, or contributions, please refer to the project documentation or contact the development team.

---

**Note**: This Vehicle Management System demonstrates robust desktop application development with database integration, fallback mechanisms, and comprehensive error handling using Java AWT.
