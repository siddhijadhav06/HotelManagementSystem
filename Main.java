package hotel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelManager hotelManager = new HotelManager();  // create object
        hotelManager.bookRoom(1, 101, "2025-10-09", "2025-10-11");

//        manager.loadRoomsFromFile();
//        manager.loadCustomersFromFile();
//        manager.loadBookingsFromFile();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Add Room");
            System.out.println("2. Add Customer");
            System.out.println("3. View All Rooms");
            System.out.println("4. View All Customers");
            System.out.println("5. Book Room");
            System.out.println("6. Checkout Room");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Room Type (Single/Double/Deluxe): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Room Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    Room room = new Room(roomNumber, type, price);
                    RoomDB.addRoom(room);
                    break;

                case 2:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String contact = sc.nextLine();
                    System.out.print("Enter Room Number to Book: ");
                    int custRoom = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String checkIn = sc.nextLine();
                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String checkOut = sc.nextLine();
                    Customer customer = new Customer(name, contact, custRoom, checkIn, checkOut);
                    CustomerDB.addCustomer(customer);
                    hotelManager.bookRoom(1, custRoom, checkIn, checkOut);
                    break;

                case 3:
                	RoomDB.viewRooms();
                    break;

                case 4:
                    hotelManager.viewCustomers();
                    break;

                case 5:
                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String ccontact = sc.nextLine();
                    System.out.print("Enter Room Number to Book: ");
                    int bRoom = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String bCheckIn = sc.nextLine();
                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String bCheckOut = sc.nextLine();
                    Customer c = new Customer(cname, ccontact, bRoom, bCheckIn, bCheckOut);
                    hotelManager.bookRoom(1, bRoom, bCheckIn, bCheckOut);
                    break;

                case 6:
                    System.out.print("Enter Room Number to Checkout: ");
                    int roomToCheckout = sc.nextInt();
                    sc.nextLine();
                    hotelManager.checkoutRoom(roomToCheckout);
                    break;

                case 7:
//                    manager.saveRoomsToFile();
//                    manager.saveCustomersToFile();
//                    manager.saveBookingsToFile();
                    System.out.println("All data saved. Exiting...");
                    exit = true;
                    break;


                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        
        sc.close();
    }
}
