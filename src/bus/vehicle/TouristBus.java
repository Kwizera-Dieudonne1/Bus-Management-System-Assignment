package bus.vehicle;

public class TouristBus extends BusManager {

    private String tourPackageName;

    public TouristBus() {
        super();
        tourPackageName = "Standard Tour";
    }

    public String getTourPackageName() {
        return tourPackageName;
    }

    public void setTourPackageName(String tourPackageName) {
        if (tourPackageName.equals("")) {
            System.out.println("Tour package name cannot be empty");
        } else {
            this.tourPackageName = tourPackageName;
        }
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("[Tourist Bus] " + getBusNumber() + " started. Tour: " + tourPackageName);
    }

    @Override
    public double calculateFare() {
        return 20.00;
    }
}
