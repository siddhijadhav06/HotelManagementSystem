package hotel;

import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoomDB {

    // Add Room
    public static void addRoom(Room room) {
        String sql = "INSERT INTO rooms (room_number, room_type, price, is_available) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, room.getRoomNumber());
            ps.setString(2, room.getType());
            ps.setDouble(3, room.getPrice());
            ps.setBoolean(4, room.isAvailable());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Room added to DB successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error adding room: " + e.getMessage());
        }
    }

    // View Rooms
    public static void viewRooms() {
        String sql = "SELECT * FROM rooms";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Rooms ---");
            while (rs.next()) {
                int number = rs.getInt("room_number");
                String type = rs.getString("room_type");
                double price = rs.getDouble("price");
                boolean available = rs.getBoolean("is_available");

                System.out.println("Room No: " + number + ", Type: " + type +
                                   ", Price: " + price + ", Available: " + available);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching rooms: " + e.getMessage());
        }
    }
    public static List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("room_number"),
                        rs.getString("room_type"),
                        rs.getDouble("price")
                );
                room.setAvailable(rs.getBoolean("is_available"));
                rooms.add(room);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching rooms: " + e.getMessage());
        }
        return rooms;
    }
    public static void markRoomAvailable(int roomNumber, boolean isAvailable) {
        String sql = "UPDATE rooms SET is_available = ? WHERE room_number = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, isAvailable);
            ps.setInt(2, roomNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating room availability: " + e.getMessage());
        }
    }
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
        return false; // room doesn't exist or not available
    }

}

