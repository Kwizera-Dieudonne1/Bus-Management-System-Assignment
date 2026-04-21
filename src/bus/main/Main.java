package bus.main;

import bus.vehicle.*;
import bus.booking.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("WELCOME TO THE BUS MANAGEMENT SYSTEM");

        Scanner sc = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("------------------------------------------");
            System.out.println("               MAIN MENU                  ");
            System.out.println("------------------------------------------");
            System.out.println("1. Add a Bus");
            System.out.println("2. Add a Passenger");
            System.out.println("3. Add a Route");
            System.out.println("4. Make a Booking");
            System.out.println("5. Make a Payment");
            System.out.println("6. Track a Bus");
            System.out.println("0. Exit");
            System.out.println("------------------------------------------");
            System.out.print("Your choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {

                System.out.println("--- ADD A NEW BUS ---");
                System.out.print("Enter bus type (city / express / luxury / school / tourist / electric): ");
                String busType = sc.nextLine().trim().toLowerCase();

                System.out.print("Bus ID: ");
                String id = sc.nextLine();

                System.out.print("Bus name: ");
                String name = sc.nextLine();

                System.out.print("How many seats? ");
                int capacity = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Current location: ");
                String location = sc.nextLine();

                System.out.print("Driver name: ");
                String driver = sc.nextLine();

                System.out.print("Bus number plate: ");
                String busNo = sc.nextLine();

                System.out.print("Route assigned: ");
                String route = sc.nextLine();

                if (busType.equals("city")) {
                    CityBus bus = new CityBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("Does it have WiFi? (yes/no): ");
                    String wifiAnswer = sc.nextLine().trim();
                    if (wifiAnswer.equals("yes")) {
                        bus.setHasWifi(true);
                    } else {
                        bus.setHasWifi(false);
                    }
                    bus.startVehicle();
                    System.out.println("City bus added: " + bus.getBusNumber());

                } else if (busType.equals("express")) {
                    ExpressBus bus = new ExpressBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("How many stops? ");
                    int stops = Integer.parseInt(sc.nextLine().trim());
                    bus.setNumberOfStops(stops);
                    bus.startVehicle();
                    System.out.println("Express bus added: " + bus.getBusNumber());

                } else if (busType.equals("luxury")) {
                    LuxuryBus bus = new LuxuryBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("Does it have Air Conditioning? (yes/no): ");
                    String acAnswer = sc.nextLine().trim();
                    if (acAnswer.equals("yes")) {
                        bus.setHasAirConditioning(true);
                    } else {
                        bus.setHasAirConditioning(false);
                    }
                    bus.startVehicle();
                    System.out.println("Luxury bus added: " + bus.getBusNumber());

                } else if (busType.equals("school")) {
                    SchoolBus bus = new SchoolBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("School name: ");
                    String school = sc.nextLine();
                    bus.setSchoolName(school);
                    bus.startVehicle();
                    System.out.println("School bus added: " + bus.getBusNumber());

                } else if (busType.equals("tourist")) {
                    TouristBus bus = new TouristBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("Tour package name: ");
                    String tourPackage = sc.nextLine();
                    bus.setTourPackageName(tourPackage);
                    bus.startVehicle();
                    System.out.println("Tourist bus added: " + bus.getBusNumber());

                } else if (busType.equals("electric")) {
                    ElectricBus bus = new ElectricBus();
                    bus.setVehicleId(id);
                    bus.setVehicleName(name);
                    bus.setCapacity(capacity);
                    bus.setCurrentLocation(location);
                    bus.setDriverName(driver);
                    bus.setBusNumber(busNo);
                    bus.setRouteAssigned(route);
                    System.out.print("Battery level (0-100): ");
                    double battery = Double.parseDouble(sc.nextLine().trim());
                    bus.setBatteryLevel(battery);
                    bus.startVehicle();
                    System.out.println("Electric bus added: " + bus.getBusNumber());

                } else {
                    System.out.println("Unknown bus type. Please try again.");
                }

            } else if (choice.equals("2")) {

                System.out.println("--- ADD A NEW PASSENGER ---");

                Passenger passenger = new Passenger();

                System.out.print("Passenger ID: ");
                String id = sc.nextLine();
                passenger.setPassengerId(id);

                System.out.print("Full name: ");
                String name = sc.nextLine();
                passenger.setName(name);

                System.out.print("Phone number: ");
                String phone = sc.nextLine();
                passenger.setPhoneNumber(phone);

                System.out.print("Email address: ");
                String email = sc.nextLine();
                passenger.setEmail(email);

                System.out.println("Passenger registered: " + passenger.getName() + " with ID " + passenger.getPassengerId());

            } else if (choice.equals("3")) {

                System.out.println("--- ADD A NEW ROUTE ---");

                Route route = new Route();

                System.out.print("Route ID: ");
                String id = sc.nextLine();
                route.setRouteId(id);

                System.out.print("Starting location: ");
                String from = sc.nextLine();
                route.setStartLocation(from);

                System.out.print("Destination: ");
                String to = sc.nextLine();
                route.setDestination(to);

                System.out.print("Distance in km: ");
                double dist = Double.parseDouble(sc.nextLine().trim());
                route.setDistanceKm(dist);

                System.out.print("Estimated time in minutes: ");
                int time = Integer.parseInt(sc.nextLine().trim());
                route.setEstimatedMinutes(time);

                System.out.println("Route added: " + route.getStartLocation() + " to " + route.getDestination());

            } else if (choice.equals("4")) {

                System.out.println("--- MAKE A BOOKING ---");

                Booking booking = new Booking();

                System.out.print("Booking ID: ");
                String bookingId = sc.nextLine();
                booking.setBookingId(bookingId);

                System.out.print("Passenger name: ");
                String passengerName = sc.nextLine();
                booking.setPassengerName(passengerName);

                System.out.print("Bus number: ");
                String busNumber = sc.nextLine();
                booking.setBusNumber(busNumber);

                System.out.print("Booking date: ");
                String date = sc.nextLine();
                booking.setBookingDate(date);

                booking.setStatus("PENDING");
                booking.confirmBooking();

                System.out.println("Booking done for " + booking.getPassengerName() + " on bus " + booking.getBusNumber());

            } else if (choice.equals("5")) {

                System.out.println("--- MAKE A PAYMENT ---");

                Payment payment = new Payment();

                System.out.print("Payment ID: ");
                String paymentId = sc.nextLine();
                payment.setPaymentId(paymentId);

                System.out.print("Amount to pay: ");
                double amount = Double.parseDouble(sc.nextLine().trim());
                payment.setAmount(amount);

                System.out.print("Payment method (CASH / CARD / MOBILE): ");
                String method = sc.nextLine().trim().toUpperCase();
                payment.setPaymentMethod(method);

                payment.processPayment();

            } else if (choice.equals("6")) {

                System.out.println("--- TRACK A BUS ---");

                BusManager bus = new BusManager();

                System.out.print("Enter bus number to track: ");
                String busNo = sc.nextLine();
                bus.setBusNumber(busNo);

                System.out.print("Enter current location: ");
                String location = sc.nextLine();
                bus.setCurrentLocation(location);

                System.out.println(bus.trackLocation());
                System.out.println("Status: " + bus.getStatus());

            } else if (choice.equals("0")) {
                System.out.println("Thank you for using the Bus Management System. Goodbye!");
                running = false;

            } else {
                System.out.println("Invalid option. Please type a number from 0 to 6.");
            }
        }
    }
}
