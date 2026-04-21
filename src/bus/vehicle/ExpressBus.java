package bus.vehicle;

public class ExpressBus extends BusManager {

    private int numberOfStops;

    public ExpressBus() {
        super();
        numberOfStops = 3;
    }

    public int getNumberOfStops() {
        return numberOfStops;
    }

    public void setNumberOfStops(int numberOfStops) {
        if (numberOfStops < 0) {
            System.out.println("Number of stops cannot be negative");
        } else {
            this.numberOfStops = numberOfStops;
        }
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[Express Bus] " + getBusNumber() + " started. Stops: " + numberOfStops);
    }

    @Override
    public double calculateFare() {
        return 8.00;
    }
}
