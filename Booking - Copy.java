package hotel;
import java.io.Serializable;

public class Booking implements Serializable{
    private static int counter = 1001; // To generate unique booking IDs
    private int bookingId;
    private Customer customer;
    private Room room;
    private static final long serialVersionUID = 1L;

    // Constructor
    public Booking(Customer customer, Room room) {
        this.bookingId = counter++;
        this.customer = customer;
        this.room = room;
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }

    // Display booking details
    @Override
    public String toString() {
        return "Booking ID: " + bookingId + " | " +
               customer.getName() + " | Room: " + room.getRoomNumber() +
               " | " + customer.getCheckInDate() + " to " + customer.getCheckOutDate();
    }
}
