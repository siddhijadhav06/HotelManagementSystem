package hotel;
import java.io.Serializable;

public class Customer implements Serializable{
    private String name;
    private String contact;
    private int roomNumber;
    private String checkInDate;
    private String checkOutDate;
    private static final long serialVersionUID = 1L;

    // Constructor
    public Customer(String name, String contact, int roomNumber, String checkInDate, String checkOutDate) {
        this.name = name;
        this.contact = contact;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // Getters
    public String getName() { return name; }
    public String getContact() { return contact; }
    public int getRoomNumber() { return roomNumber; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }

    // Display customer details
    @Override
    public String toString() {
        return name + " | " + contact + " | Room: " + roomNumber + " | " + checkInDate + " to " + checkOutDate;
    }
}
