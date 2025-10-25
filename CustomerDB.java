package hotel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDB {

    // Add Customer to DB
    public static void addCustomer(Customer customer) {
        String sql = "INSERT INTO customers (name, contact, room_number, check_in, check_out) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getContact());
            ps.setInt(3, customer.getRoomNumber());
            ps.setDate(4, Date.valueOf(customer.getCheckInDate()));
            ps.setDate(5, Date.valueOf(customer.getCheckOutDate()));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Customer added successfully to DB!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding customer: " + e.getMessage());
        }
    }

    // Get all Customers from DB
    public static List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Customer c = new Customer(
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getInt("room_number"),
                        rs.getDate("check_in").toString(),
                        rs.getDate("check_out").toString()
                );
                customers.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching customers: " + e.getMessage());
        }
        return customers;
    }
    public static Customer getCustomerByRoom(int roomNumber) {
        String sql = "SELECT * FROM customers WHERE room_number = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Customer(
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getInt("room_number"),
                    rs.getDate("check_in").toString(),
                    rs.getDate("check_out").toString()
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching customer: " + e.getMessage());
        }
        return null; // no customer found
    }
    public static void removeCustomer(int roomNumber) {
        String sql = "DELETE FROM customers WHERE room_number = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, roomNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error removing customer: " + e.getMessage());
        }
    }

}
