package models;


public class Vehicle {

    private int vehicleId;
    private String vehicleNumber;
    private String vehicleType;
    private int capacity;
    private String driverName;
    private boolean available;

    public Vehicle() {
    }

    public Vehicle(int vehicleId,
                   String vehicleNumber,
                   String vehicleType,
                   int capacity,
                   String driverName,
                   boolean available) {

        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.capacity = capacity;
        this.driverName = driverName;
        this.available = available;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDriverName() {
        return driverName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayVehicle() {

        System.out.println("\n========== Vehicle ==========");

        System.out.println("Vehicle ID     : " + vehicleId);

        System.out.println("Vehicle Number : " + vehicleNumber);

        System.out.println("Type           : " + vehicleType);

        System.out.println("Capacity       : "
                + capacity + " kg");

        System.out.println("Driver         : " + driverName);

        System.out.println("Available      : "
                + (available ? "Yes" : "No"));
    }
}