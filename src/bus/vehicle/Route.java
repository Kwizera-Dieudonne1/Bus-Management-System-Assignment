package bus.vehicle;

public class Route {

    private String routeId;
    private String startLocation;
    private String destination;
    private double distanceKm;
    private int estimatedMinutes;

    public Route() {
        routeId = "R000";
        startLocation = "Unknown";
        destination = "Unknown";
        distanceKm = 0;
        estimatedMinutes = 0;
    }

    public String getRouteId() {
        return routeId;
    }

    public void setRouteId(String routeId) {
        this.routeId = routeId;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public void setStartLocation(String startLocation) {
        if (startLocation.equals("")) {
            System.out.println("Start location cannot be empty");
        } else {
            this.startLocation = startLocation;
        }
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination.equals("")) {
            System.out.println("Destination cannot be empty");
        } else {
            this.destination = destination;
        }
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        if (distanceKm <= 0) {
            System.out.println("Distance must be greater than 0");
        } else {
            this.distanceKm = distanceKm;
        }
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public void setEstimatedMinutes(int estimatedMinutes) {
        if (estimatedMinutes <= 0) {
            System.out.println("Estimated time must be greater than 0");
        } else {
            this.estimatedMinutes = estimatedMinutes;
        }
    }
}
