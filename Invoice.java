package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Invoice {
    private Customer customer;
    private Room room;
    private long numberOfDays;
    private double totalAmount;

    // Constructor calculates number of days and total amount
    public Invoice(Customer customer, Room room) {
        this.customer = customer;
        this.room = room;
        this.numberOfDays = calculateDays(customer.getCheckInDate(), customer.getCheckOutDate());
        this.totalAmount = numberOfDays * room.getPrice();
    }

    // Helper method to calculate number of days
    private long calculateDays(String checkIn, String checkOut) {
        LocalDate inDate = LocalDate.parse(checkIn);
        LocalDate outDate = LocalDate.parse(checkOut);
        return ChronoUnit.DAYS.between(inDate, outDate);
    }

    // Display invoice
    public void printInvoice() {
        System.out.println("\n--- Invoice"
        		+ " ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getType());
        System.out.println("Check-In: " + customer.getCheckInDate());
        System.out.println("Check-Out: " + customer.getCheckOutDate());
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("----------------\n");
    }

    // Getter for total amount
    public double getTotalAmount() { return totalAmount; }
}
