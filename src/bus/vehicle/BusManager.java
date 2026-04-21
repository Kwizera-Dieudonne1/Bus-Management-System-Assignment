package bus.vehicle;

import bus.operation.Bookable;
import bus.operation.Trackable;

public class BusManager extends Vehicle implements Bookable, Trackable {

    private String driverName;
    private String busNumber;
    private String routeAssigned;
    private int bookedSeats;

    public BusManager() {
        super();
        driverName = "No Driver";
        busNumber = "BUS-000";
        routeAssigned = "None";
        bookedSeats = 0;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        if (driverName.equals("")) {
            System.out.println("Driver name cannot be empty");
        } else {
            this.driverName = driverName;
        }
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        if (busNumber.equals("")) {
            System.out.println("Bus number cannot be empty");
        } else {
            this.busNumber = busNumber;
        }
    }

    public String getRouteAssigned() {
        return routeAssigned;
    }

    public void setRouteAssigned(String routeAssigned) {
        this.routeAssigned = routeAssigned;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println(busNumber + " has started.");
    }

    @Override
    public void stopVehicle() {
        setStatus("Stopped");
        System.out.println(busNumber + " has stopped.");
    }

    @Override
    public double calculateFuelConsumption(double km) {
        double fuel = km * 0.35;
        System.out.println("Fuel needed for " + km + " km: " + fuel + " litres");
        return fuel;
    }

    @Override
    public boolean checkAvailability() {
        if (bookedSeats < getCapacity()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println(busNumber + " maintenance check done. All OK.");
    }

    @Override
    public String generateVehicleReport() {
        return "Bus Number: " + busNumber + "\n" +
               "Driver: " + driverName + "\n" +
               "Route: " + routeAssigned + "\n" +
               "Capacity: " + getCapacity() + "\n" +
               "Seats Booked: " + bookedSeats + "\n" +
               "Status: " + getStatus();
    }

    @Override
    public void bookSeat(String passengerName, int seatNumber) {
        if (bookedSeats >= getCapacity()) {
            System.out.println("Sorry! The bus is full.");
        } else {
            bookedSeats = bookedSeats + 1;
            System.out.println("Seat " + seatNumber + " booked for " + passengerName + ". Enjoy your ride!");
        }
    }

    @Override
    public void cancelBooking(String bookingId) {
        if (bookedSeats > 0) {
            bookedSeats = bookedSeats - 1;
        }
        System.out.println("Booking " + bookingId + " has been cancelled.");
    }

    @Override
    public double calculateFare() {
        return 5.00;
    }

    @Override
    public String trackLocation() {
        return busNumber + " is currently at: " + getCurrentLocation();
    }

    @Override
    public void updateStatus(String newStatus) {
        setStatus(newStatus);
        System.out.println(busNumber + " status is now: " + newStatus);
    }
}
