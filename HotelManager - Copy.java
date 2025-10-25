package hotel;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class HotelManager {
    private List<Room> rooms;
    private List<Customer> customers;
    private List<Booking> bookings;

    // Constructor
    public HotelManager() {
        rooms = new ArrayList<>();
        customers = new ArrayList<>();
        bookings = new ArrayList<>();
    }


    // Add Room
    public void addRoom(Room room) {
        RoomDB.addRoom(room); // Add room to DB
    }

    // View All Rooms
 // In HotelManager.java
    public void viewRooms() {
        List<Room> rooms = RoomDB.getAllRooms();  // Fetch all rooms from DB
        if (rooms.isEmpty()) {
            System.out.println("No rooms found in database!");
            return;
        }

        System.out.println("\n--- All Rooms ---");
        for (Room r : rooms) {
            System.out.println(r);  // Print each room
        }
    }    

    // Add Customer
    public void addCustomer(Customer customer) {
        CustomerDB.addCustomer(customer); // Add customer to DB
    }

    // View All Customers
    public void viewCustomers() {
        List<Customer> allCustomers = CustomerDB.getAllCustomers();
        if (allCustomers.isEmpty()) {
            System.out.println("No customers!");
        } else {
            System.out.println("\n--- All Customers ---");
            for (Customer c : allCustomers) {
                System.out.println(c);
            }
        }
    }

 // ✅ Book Room using DB
    public void bookRoom(int customerId, int roomNumber, String checkIn, String checkOut) {
        if (!BookingDB.isRoomAvailable(roomNumber)) {
            System.out.println("Room not available or does not exist!");
            return;
        }
        BookingDB.bookRoom(customerId, roomNumber, checkIn, checkOut);
    }

    // ✅ Checkout Room using DB
    public void checkoutRoom(int roomNumber) {
        BookingDB.checkoutRoom(roomNumber);
    }

}
