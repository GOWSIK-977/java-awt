import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VehicleManagementSystem extends Frame {
    private TextField tfVehicleId, tfVehicleName, tfVehicleType, tfBrand, tfModel, 
                     tfYear, tfColor, tfRegistrationNumber, tfPrice, tfSearch;
    private TextArea taDisplay;
    private Button btnAdd, btnUpdate, btnDelete, btnViewAll, btnSearch, btnClear, btnExit;
    private VehicleDAO vehicleDAO;
    
    public VehicleManagementSystem() {
        vehicleDAO = new VehicleDAO();
        initializeUI();
    }
    
    private void initializeUI() {
        // Set frame properties
        setTitle("Vehicle Management System");
        setSize(900, 700);
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        
        // Create panels
        Panel inputPanel = createInputPanel();
        Panel buttonPanel = createButtonPanel();
        Panel displayPanel = createDisplayPanel();
        
        // Add panels to frame
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(displayPanel, BorderLayout.SOUTH);
        
        // Add window listener
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });
        
        // Center the frame
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private Panel createInputPanel() {
        Panel inputPanel = new Panel(new GridLayout(10, 2, 5, 5));
        inputPanel.setBackground(new Color(220, 220, 220));
        
        // Initialize text fields
        tfVehicleId = new TextField();
        tfVehicleName = new TextField();
        tfVehicleType = new TextField();
        tfBrand = new TextField();
        tfModel = new TextField();
        tfYear = new TextField();
        tfColor = new TextField();
        tfRegistrationNumber = new TextField();
        tfPrice = new TextField();
        tfSearch = new TextField();
        
        // Add components to input panel
        inputPanel.add(new Label("Vehicle ID:"));
        inputPanel.add(tfVehicleId);
        
        inputPanel.add(new Label("Vehicle Name:"));
        inputPanel.add(tfVehicleName);
        
        inputPanel.add(new Label("Vehicle Type:"));
        inputPanel.add(tfVehicleType);
        
        inputPanel.add(new Label("Brand:"));
        inputPanel.add(tfBrand);
        
        inputPanel.add(new Label("Model:"));
        inputPanel.add(tfModel);
        
        inputPanel.add(new Label("Year:"));
        inputPanel.add(tfYear);
        
        inputPanel.add(new Label("Color:"));
        inputPanel.add(tfColor);
        
        inputPanel.add(new Label("Registration Number:"));
        inputPanel.add(tfRegistrationNumber);
        
        inputPanel.add(new Label("Price:"));
        inputPanel.add(tfPrice);
        
        inputPanel.add(new Label("Search:"));
        inputPanel.add(tfSearch);
        
        return inputPanel;
    }
    
    private Panel createButtonPanel() {
        Panel buttonPanel = new Panel(new FlowLayout());
        buttonPanel.setBackground(new Color(200, 200, 200));
        
        // Create buttons
        btnAdd = new Button("Add Vehicle");
        btnUpdate = new Button("Update Vehicle");
        btnDelete = new Button("Delete Vehicle");
        btnViewAll = new Button("View All Vehicles");
        btnSearch = new Button("Search");
        btnClear = new Button("Clear");
        btnExit = new Button("Exit");
        
        // Set button colors
        btnAdd.setBackground(new Color(70, 130, 180));
        btnUpdate.setBackground(new Color(60, 179, 113));
        btnDelete.setBackground(new Color(220, 20, 60));
        btnViewAll.setBackground(new Color(255, 140, 0));
        btnSearch.setBackground(new Color(147, 112, 219));
        btnClear.setBackground(new Color(169, 169, 169));
        btnExit.setBackground(new Color(128, 128, 128));
        
        // Set button foreground colors
        btnAdd.setForeground(Color.WHITE);
        btnUpdate.setForeground(Color.WHITE);
        btnDelete.setForeground(Color.WHITE);
        btnViewAll.setForeground(Color.WHITE);
        btnSearch.setForeground(Color.WHITE);
        btnClear.setForeground(Color.WHITE);
        btnExit.setForeground(Color.WHITE);
        
        // Add action listeners
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addVehicle();
            }
        });
        
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateVehicle();
            }
        });
        
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteVehicle();
            }
        });
        
        btnViewAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewAllVehicles();
            }
        });
        
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchVehicles();
            }
        });
        
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                System.exit(0);
            }
        });
        
        // Add buttons to panel
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnViewAll);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);
        
        return buttonPanel;
    }
    
    private Panel createDisplayPanel() {
        Panel displayPanel = new Panel(new BorderLayout());
        displayPanel.setBackground(new Color(180, 180, 180));
        
        taDisplay = new TextArea(15, 80);
        taDisplay.setEditable(false);
        taDisplay.setBackground(Color.WHITE);
        taDisplay.setForeground(Color.BLACK);
        taDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        displayPanel.add(new Label("Vehicle List:"), BorderLayout.NORTH);
        displayPanel.add(taDisplay, BorderLayout.CENTER);
        
        return displayPanel;
    }
    
    private void addVehicle() {
        try {
            if (!validateInput()) return;
            
            Vehicle vehicle = createVehicleFromInput();
            
            if (vehicleDAO.addVehicle(vehicle)) {
                showMessage("Vehicle added successfully!");
                clearFields();
                viewAllVehicles();
            } else {
                Vehicle existingById = vehicleDAO.getVehicleById(vehicle.getVehicleId());
                if (existingById != null) {
                    showMessage("Failed to add vehicle. Vehicle ID already exists.");
                    return;
                }
                List<Vehicle> all = vehicleDAO.getAllVehicles();
                boolean regDup = false;
                for (Vehicle v : all) {
                    if (v.getRegistrationNumber().equalsIgnoreCase(vehicle.getRegistrationNumber())) {
                        regDup = true;
                        break;
                    }
                }
                if (regDup) {
                    showMessage("Failed to add vehicle. Registration Number already exists.");
                } else {
                    showMessage("Failed to add vehicle. Try again.");
                }
            }
            
        } catch (NumberFormatException e) {
            showMessage("Please enter valid numeric values for Year and Price.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }
    
    private void updateVehicle() {
        try {
            String vehicleId = tfVehicleId.getText().trim();
            if (vehicleId.isEmpty()) {
                showMessage("Please enter Vehicle ID to update.");
                return;
            }
            
            if (!validateInput()) return;
            
            Vehicle vehicle = createVehicleFromInput();
            
            if (vehicleDAO.updateVehicle(vehicle)) {
                showMessage("Vehicle updated successfully!");
                clearFields();
                viewAllVehicles();
            } else {
                showMessage("Failed to update vehicle. Vehicle not found.");
            }
            
        } catch (NumberFormatException e) {
            showMessage("Please enter valid numeric values for Year and Price.");
        } catch (Exception e) {
            showMessage("Error: " + e.getMessage());
        }
    }
    
    private void deleteVehicle() {
        String vehicleId = tfVehicleId.getText().trim();
        if (vehicleId.isEmpty()) {
            showMessage("Please enter Vehicle ID to delete.");
            return;
        }
        
        if (vehicleDAO.deleteVehicle(vehicleId)) {
            showMessage("Vehicle deleted successfully!");
            clearFields();
            viewAllVehicles();
        } else {
            showMessage("Failed to delete vehicle. Vehicle not found.");
        }
    }
    
    private void viewAllVehicles() {
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        displayVehicles(vehicles);
    }
    
    private void searchVehicles() {
        String keyword = tfSearch.getText().trim();
        if (keyword.isEmpty()) {
            viewAllVehicles();
            return;
        }
        
        List<Vehicle> vehicles = vehicleDAO.searchVehicles(keyword);
        displayVehicles(vehicles);
    }
    
    private void displayVehicles(List<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            taDisplay.setText("No vehicles found.");
            return;
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-8s %-15s %-12s %-10s %-10s %-6s %-8s %-15s %-10s %-12s\n",
                "ID", "Name", "Type", "Brand", "Model", "Year", "Color", "Reg No", "Price", "Status"));
        sb.append("------------------------------------------------------------------------------------------------------------------------\n");
        
        for (Vehicle vehicle : vehicles) {
            sb.append(String.format("%-8s %-15s %-12s %-10s %-10s %-6d %-8s %-15s $%-9.2f %-12s\n",
                    vehicle.getVehicleId(),
                    vehicle.getVehicleName(),
                    vehicle.getVehicleType(),
                    vehicle.getBrand(),
                    vehicle.getModel(),
                    vehicle.getYear(),
                    vehicle.getColor(),
                    vehicle.getRegistrationNumber(),
                    vehicle.getPrice(),
                    vehicle.getStatus()));
        }
        
        taDisplay.setText(sb.toString());
    }
    
    private Vehicle createVehicleFromInput() throws NumberFormatException {
        return new Vehicle(
            tfVehicleId.getText().trim(),
            tfVehicleName.getText().trim(),
            tfVehicleType.getText().trim(),
            tfBrand.getText().trim(),
            tfModel.getText().trim(),
            Integer.parseInt(tfYear.getText().trim()),
            tfColor.getText().trim(),
            tfRegistrationNumber.getText().trim(),
            Double.parseDouble(tfPrice.getText().trim())
        );
    }
    
    private boolean validateInput() {
        if (tfVehicleId.getText().trim().isEmpty() ||
            tfVehicleName.getText().trim().isEmpty() ||
            tfVehicleType.getText().trim().isEmpty() ||
            tfBrand.getText().trim().isEmpty() ||
            tfModel.getText().trim().isEmpty() ||
            tfYear.getText().trim().isEmpty() ||
            tfColor.getText().trim().isEmpty() ||
            tfRegistrationNumber.getText().trim().isEmpty() ||
            tfPrice.getText().trim().isEmpty()) {
            
            showMessage("Please fill in all fields.");
            return false;
        }
        
        try {
            int year = Integer.parseInt(tfYear.getText().trim());
            if (year < 1900 || year > 2030) {
                showMessage("Please enter a valid year between 1900 and 2030.");
                return false;
            }
            
            double price = Double.parseDouble(tfPrice.getText().trim());
            if (price < 0) {
                showMessage("Price cannot be negative.");
                return false;
            }
            
        } catch (NumberFormatException e) {
            showMessage("Please enter valid numeric values for Year and Price.");
            return false;
        }
        
        return true;
    }
    
    private void clearFields() {
        tfVehicleId.setText("");
        tfVehicleName.setText("");
        tfVehicleType.setText("");
        tfBrand.setText("");
        tfModel.setText("");
        tfYear.setText("");
        tfColor.setText("");
        tfRegistrationNumber.setText("");
        tfPrice.setText("");
        tfSearch.setText("");
    }
    
    private void showMessage(String message) {
        Dialog dialog = new Dialog(this, "Message", true);
        dialog.setLayout(new FlowLayout());
        dialog.setSize(300, 100);
        dialog.setLocationRelativeTo(this);
        
        Label label = new Label(message);
        Button okButton = new Button("OK");
        
        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        dialog.add(label);
        dialog.add(okButton);
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        new VehicleManagementSystem();
    }
}