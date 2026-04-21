package bus.vehicle;

public class CityBus extends BusManager {

    private boolean hasWifi;

    public CityBus() {
        super();
        hasWifi = false;
    }

    public boolean isHasWifi() {
        return hasWifi;
    }

    public void setHasWifi(boolean hasWifi) {
        this.hasWifi = hasWifi;
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        if (hasWifi) {
            System.out.println("[City Bus] " + getBusNumber() + " started. WiFi: Available");
        } else {
            System.out.println("[City Bus] " + getBusNumber() + " started. WiFi: Not Available");
        }
    }

    @Override
    public double calculateFuelConsumption(double km) {
        double fuel = km * 0.40;
        System.out.println("[City Bus] Fuel for " + km + " km = " + fuel + " litres");
        return fuel;
    }
}
