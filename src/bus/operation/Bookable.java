package bus.operation;

public interface Bookable {
    public void bookSeat(String passengerName, int seatNumber);
    public void cancelBooking(String bookingId);
    public double calculateFare();
}
