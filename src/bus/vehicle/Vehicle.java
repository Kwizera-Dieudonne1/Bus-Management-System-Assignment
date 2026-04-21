package bus.vehicle;

public abstract class Vehicle {

    private String vehicleId;
    private String vehicleName;
    private int capacity;
    private String fuelType;
    private String currentLocation;
    private String status;

    public Vehicle() {
        vehicleId = "V000";
        vehicleName = "Unknown";
        capacity = 0;
        fuelType = "Diesel";
        currentLocation = "Depot";
        status = "Idle";
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        if (vehicleId.equals("")) {
            System.out.println("Invalid vehicle ID");
        } else {
            this.vehicleId = vehicleId;
        }
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        if (vehicleName.equals("")) {
            System.out.println("Invalid vehicle name");
        } else {
            this.vehicleName = vehicleName;
        }
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            System.out.println("Capacity must be greater than 0");
        } else {
            this.capacity = capacity;
        }
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract void startVehicle();
    public abstract void stopVehicle();
    public abstract double calculateFuelConsumption(double km);
    public abstract boolean checkAvailability();
    public abstract void performMaintenanceCheck();
    public abstract String generateVehicleReport();
}
