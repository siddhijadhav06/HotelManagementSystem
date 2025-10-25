package hotel;
import java.io.Serializable;

public class Room implements Serializable {
    private int roomNumber;
    private String type;      // Single, Double, Deluxe
    private double price;
    private boolean isAvailable;
    private static final long serialVersionUID = 1L;

    // Constructor
    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isAvailable = true; // By default room is available
    }

    // Getters
    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }

    // Setter for availability
    public void setAvailable(boolean available) { this.isAvailable = available; }

    // Display room details
    @Override
    public String toString() {
        return roomNumber + " | " + type + " | " + price + " | " + (isAvailable ? "Available" : "Occupied");
    }
}
