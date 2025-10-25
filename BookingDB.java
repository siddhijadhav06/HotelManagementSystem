package hotel;

import java.sql.*;

public class BookingDB {

    // ✅ Check if a room is available
    public static boolean isRoomAvailable(int roomNumber) {
        String sql = "SELECT is_available FROM rooms WHERE room_number = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roomNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getBoolean("is_available");
            }

        } catch (SQLException e) {
            System.out.println("Error checking room availability: " + e.getMessage());
        }
        return false;
    }
    // ✅ Book a room (insert booking + mark unavailable)
    public static void bookRoom(int customerId, int roomNumber, String checkIn, String checkOut) {
        String insertBooking = "INSERT INTO bookings (customer_id, room_number, check_in, check_out) VALUES (?, ?, ?, ?)";
        String updateRoom = "UPDATE rooms SET is_available = 0 WHERE room_number = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Start transaction

            try (PreparedStatement ps1 = con.prepareStatement(insertBooking);
                 PreparedStatement ps2 = con.prepareStatement(updateRoom)) {

                ps1.setInt(1, customerId);
                ps1.setInt(2, roomNumber);
                ps1.setString(3, checkIn);
                ps1.setString(4, checkOut);
                ps1.executeUpdate();

                ps2.setInt(1, roomNumber);
                ps2.executeUpdate();

                con.commit();
                System.out.println("Room booked successfully!");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Booking failed: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ✅ Checkout a room (mark available + remove booking)
    public static void checkoutRoom(int roomNumber) {
        String deleteBooking = "DELETE FROM bookings WHERE room_number = ?";
        String updateRoom = "UPDATE rooms SET is_available = 1 WHERE room_number = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(deleteBooking);
                 PreparedStatement ps2 = con.prepareStatement(updateRoom)) {

                ps1.setInt(1, roomNumber);
                ps1.executeUpdate();

                ps2.setInt(1, roomNumber);
                ps2.executeUpdate();

                con.commit();
                System.out.println("Checkout successful! Room is now available.");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Checkout failed: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

