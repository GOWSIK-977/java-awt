import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class VehicleDAO {
    // In-memory fallback when DB is unavailable
    private static final Map<String, Vehicle> MEMORY_STORE = new HashMap<>(); // key: vehicleId
    private static final Set<String> MEMORY_REG_NOS = new HashSet<>();
    private static int memoryAutoIncId = 1;
    
    private boolean isDbAvailable(Connection c) {
        return c != null;
    }
    
    // Helpers for memory mode
    private boolean memoryAdd(Vehicle v) {
        if (MEMORY_STORE.containsKey(v.getVehicleId())) return false;
        if (MEMORY_REG_NOS.contains(v.getRegistrationNumber())) return false;
        // assign synthetic numeric id field for display consistency
        v.setId(memoryAutoIncId++);
        MEMORY_STORE.put(v.getVehicleId(), v);
        MEMORY_REG_NOS.add(v.getRegistrationNumber());
        return true;
    }
    
    private List<Vehicle> memoryAll() {
        return new ArrayList<>(MEMORY_STORE.values());
    }
    
    private Vehicle memoryGet(String vehicleId) {
        return MEMORY_STORE.get(vehicleId);
    }
    
    private boolean memoryUpdate(Vehicle v) {
        Vehicle existing = MEMORY_STORE.get(v.getVehicleId());
        if (existing == null) return false;
        // if reg no changes, ensure uniqueness
        if (!existing.getRegistrationNumber().equals(v.getRegistrationNumber())) {
            if (MEMORY_REG_NOS.contains(v.getRegistrationNumber())) return false;
            MEMORY_REG_NOS.remove(existing.getRegistrationNumber());
            MEMORY_REG_NOS.add(v.getRegistrationNumber());
        }
        v.setId(existing.getId());
        MEMORY_STORE.put(v.getVehicleId(), v);
        return true;
    }
    
    private boolean memoryDelete(String vehicleId) {
        Vehicle removed = MEMORY_STORE.remove(vehicleId);
        if (removed != null) {
            MEMORY_REG_NOS.remove(removed.getRegistrationNumber());
            return true;
        }
        return false;
    }
    
    private List<Vehicle> memorySearch(String keyword) {
        String k = keyword.toLowerCase();
        return MEMORY_STORE.values().stream().filter(v ->
            v.getVehicleId().toLowerCase().contains(k) ||
            v.getVehicleName().toLowerCase().contains(k) ||
            v.getBrand().toLowerCase().contains(k) ||
            v.getModel().toLowerCase().contains(k) ||
            v.getRegistrationNumber().toLowerCase().contains(k)
        ).collect(Collectors.toList());
    }
    
    // Add a new vehicle
    public boolean addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (vehicle_id, vehicle_name, vehicle_type, brand, model, year, color, registration_number, price, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memoryAdd(vehicle);
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vehicle.getVehicleId());
            statement.setString(2, vehicle.getVehicleName());
            statement.setString(3, vehicle.getVehicleType());
            statement.setString(4, vehicle.getBrand());
            statement.setString(5, vehicle.getModel());
            statement.setInt(6, vehicle.getYear());
            statement.setString(7, vehicle.getColor());
            statement.setString(8, vehicle.getRegistrationNumber());
            statement.setDouble(9, vehicle.getPrice());
            statement.setString(10, vehicle.getStatus());
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Error adding vehicle: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicles ORDER BY id";
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memoryAll();
        }
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Vehicle vehicle = new Vehicle();
                vehicle.setId(resultSet.getInt("id"));
                vehicle.setVehicleId(resultSet.getString("vehicle_id"));
                vehicle.setVehicleName(resultSet.getString("vehicle_name"));
                vehicle.setVehicleType(resultSet.getString("vehicle_type"));
                vehicle.setBrand(resultSet.getString("brand"));
                vehicle.setModel(resultSet.getString("model"));
                vehicle.setYear(resultSet.getInt("year"));
                vehicle.setColor(resultSet.getString("color"));
                vehicle.setRegistrationNumber(resultSet.getString("registration_number"));
                vehicle.setPrice(resultSet.getDouble("price"));
                vehicle.setStatus(resultSet.getString("status"));
                vehicles.add(vehicle);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving vehicles: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return vehicles;
    }
    
    // Get vehicle by ID
    public Vehicle getVehicleById(String vehicleId) {
        String sql = "SELECT * FROM vehicles WHERE vehicle_id = ?";
        Vehicle vehicle = null;
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memoryGet(vehicleId);
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vehicleId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                vehicle = new Vehicle();
                vehicle.setId(resultSet.getInt("id"));
                vehicle.setVehicleId(resultSet.getString("vehicle_id"));
                vehicle.setVehicleName(resultSet.getString("vehicle_name"));
                vehicle.setVehicleType(resultSet.getString("vehicle_type"));
                vehicle.setBrand(resultSet.getString("brand"));
                vehicle.setModel(resultSet.getString("model"));
                vehicle.setYear(resultSet.getInt("year"));
                vehicle.setColor(resultSet.getString("color"));
                vehicle.setRegistrationNumber(resultSet.getString("registration_number"));
                vehicle.setPrice(resultSet.getDouble("price"));
                vehicle.setStatus(resultSet.getString("status"));
            }
            resultSet.close();
        } catch (SQLException e) {
            System.err.println("Error retrieving vehicle: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return vehicle;
    }
    
    // Update vehicle
    public boolean updateVehicle(Vehicle vehicle) {
        String sql = "UPDATE vehicles SET vehicle_name = ?, vehicle_type = ?, brand = ?, model = ?, " +
                    "year = ?, color = ?, registration_number = ?, price = ?, status = ? WHERE vehicle_id = ?";
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memoryUpdate(vehicle);
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vehicle.getVehicleName());
            statement.setString(2, vehicle.getVehicleType());
            statement.setString(3, vehicle.getBrand());
            statement.setString(4, vehicle.getModel());
            statement.setInt(5, vehicle.getYear());
            statement.setString(6, vehicle.getColor());
            statement.setString(7, vehicle.getRegistrationNumber());
            statement.setDouble(8, vehicle.getPrice());
            statement.setString(9, vehicle.getStatus());
            statement.setString(10, vehicle.getVehicleId());
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Error updating vehicle: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    // Delete vehicle
    public boolean deleteVehicle(String vehicleId) {
        String sql = "DELETE FROM vehicles WHERE vehicle_id = ?";
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memoryDelete(vehicleId);
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, vehicleId);
            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting vehicle: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }
    
    // Search vehicles
    public List<Vehicle> searchVehicles(String keyword) {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE vehicle_id LIKE ? OR vehicle_name LIKE ? OR brand LIKE ? OR model LIKE ? OR registration_number LIKE ?";
        Connection connection = DatabaseConnection.getConnection();
        if (!isDbAvailable(connection)) {
            return memorySearch(keyword);
        }
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            for (int i = 1; i <= 5; i++) {
                statement.setString(i, searchPattern);
            }
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Vehicle vehicle = new Vehicle();
                vehicle.setId(resultSet.getInt("id"));
                vehicle.setVehicleId(resultSet.getString("vehicle_id"));
                vehicle.setVehicleName(resultSet.getString("vehicle_name"));
                vehicle.setVehicleType(resultSet.getString("vehicle_type"));
                vehicle.setBrand(resultSet.getString("brand"));
                vehicle.setModel(resultSet.getString("model"));
                vehicle.setYear(resultSet.getInt("year"));
                vehicle.setColor(resultSet.getString("color"));
                vehicle.setRegistrationNumber(resultSet.getString("registration_number"));
                vehicle.setPrice(resultSet.getDouble("price"));
                vehicle.setStatus(resultSet.getString("status"));
                vehicles.add(vehicle);
            }
            resultSet.close();
        } catch (SQLException e) {
            System.err.println("Error searching vehicles: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return vehicles;
    }
}