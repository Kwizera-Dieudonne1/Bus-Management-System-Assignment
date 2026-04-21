package bus.vehicle;

public class LuxuryBus extends BusManager {

    private boolean hasAirConditioning;

    public LuxuryBus() {
        super();
        hasAirConditioning = true;
    }

    public boolean isHasAirConditioning() {
        return hasAirConditioning;
    }

    public void setHasAirConditioning(boolean hasAirConditioning) {
        this.hasAirConditioning = hasAirConditioning;
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[Luxury Bus] " + getBusNumber() + " started. AC: " + hasAirConditioning);
    }

    @Override
    public double calculateFare() {
        return 15.00;
    }
}
