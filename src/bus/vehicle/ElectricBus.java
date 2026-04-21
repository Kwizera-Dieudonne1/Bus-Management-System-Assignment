package bus.vehicle;

public class ElectricBus extends BusManager {

    private double batteryLevel;

    public ElectricBus() {
        super();
        batteryLevel = 100;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        if (batteryLevel < 0 || batteryLevel > 100) {
            System.out.println("Battery level must be between 0 and 100");
        } else {
            this.batteryLevel = batteryLevel;
        }
    }

    @Override
    public void startVehicle() {
        if (batteryLevel < 10) {
            System.out.println("[Electric Bus] Cannot start! Battery too low: " + batteryLevel + "%");
        } else {
            setStatus("Running");
            System.out.println("[Electric Bus] " + getBusNumber() + " started. Battery: " + batteryLevel + "%");
        }
    }

    @Override
    public double calculateFuelConsumption(double km) {
        double energy = km * 1.5;
        System.out.println("[Electric Bus] Energy needed for " + km + " km: " + energy + " kWh");
        return energy;
    }
}
