public class Vehicle {
    private int id;
    private String vehicleId;
    private String vehicleName;
    private String vehicleType;
    private String brand;
    private String model;
    private int year;
    private String color;
    private String registrationNumber;
    private double price;
    private String status;
    
    // Constructors
    public Vehicle() {}
    
    public Vehicle(String vehicleId, String vehicleName, String vehicleType, String brand, 
                  String model, int year, String color, String registrationNumber, double price) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.registrationNumber = registrationNumber;
        this.price = price;
        this.status = "Available";
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    
    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }
    
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("Vehicle{id=%d, vehicleId='%s', name='%s', type='%s', brand='%s', model='%s', year=%d, color='%s', regNo='%s', price=%.2f, status='%s'}",
                id, vehicleId, vehicleName, vehicleType, brand, model, year, color, registrationNumber, price, status);
    }
}