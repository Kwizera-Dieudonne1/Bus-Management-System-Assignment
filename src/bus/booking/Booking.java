package bus.booking;

public class Booking {

    private String bookingId;
    private String passengerName;
    private String busNumber;
    private String bookingDate;
    private String status;

    public Booking() {
        bookingId = "B000";
        passengerName = "Unknown";
        busNumber = "BUS-000";
        bookingDate = "N/A";
        status = "PENDING";
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status.equals("PENDING") || status.equals("CONFIRMED") || status.equals("CANCELLED")) {
            this.status = status;
        } else {
            System.out.println("Invalid status");
        }
    }

    public void confirmBooking() {
        status = "CONFIRMED";
        System.out.println("Booking " + bookingId + " is CONFIRMED for " + passengerName);
    }

    public void cancelBooking() {
        status = "CANCELLED";
        System.out.println("Booking " + bookingId + " has been CANCELLED.");
    }
}
