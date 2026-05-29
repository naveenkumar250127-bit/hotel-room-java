import java.sql.*;

public class HotelController {

    // ── ADD ROOM ──────────────────────────────────────────────
    void addRoom(int roomNo, String roomType) {
        String sql = "INSERT INTO rooms (room_no, room_type) VALUES (?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            ps.setString(2, roomType);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // ── DISPLAY ROOMS ─────────────────────────────────────────
    void displayRooms() {
        String sql = "SELECT * FROM rooms";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nRoom Details");
            while (rs.next()) {
                boolean booked = rs.getBoolean("booked");
                System.out.println(
                    "Room No: "   + rs.getInt("room_no") +
                    " | Type: "   + rs.getString("room_type") +
                    " | Status: " + (booked ? "Booked" : "Available") +
                    " | Customer: " + (booked ? rs.getString("customer_name") : "-")
                );
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // ── SEARCH ROOM ───────────────────────────────────────────
    boolean searchRoom(int roomNo) {
        String sql = "SELECT room_no FROM rooms WHERE room_no = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            return ps.executeQuery().next();   // true = found
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // ── BOOK ROOM ─────────────────────────────────────────────
    String bookRoom(int roomNo, String customerName) {
        String check = "SELECT booked FROM rooms WHERE room_no = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(check)) {
            ps.setInt(1, roomNo);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return "Room Not Found";
            if (rs.getBoolean("booked")) return "Room Already Booked";

            String update = "UPDATE rooms SET booked=TRUE, customer_name=? WHERE room_no=?";
            try (PreparedStatement up = DBConnection.getConnection().prepareStatement(update)) {
                up.setString(1, customerName);
                up.setInt(2, roomNo);
                up.executeUpdate();
            }
            return "Room Booked Successfully";

        } catch (SQLException e) { e.printStackTrace(); return "Error"; }
    }

    // ── CHECK OUT ─────────────────────────────────────────────
    String checkOut(int roomNo) {
        String check = "SELECT booked FROM rooms WHERE room_no = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(check)) {
            ps.setInt(1, roomNo);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return "Room Not Found";
            if (!rs.getBoolean("booked")) return "Room is Already Empty";

            String update = "UPDATE rooms SET booked=FALSE, customer_name='' WHERE room_no=?";
            try (PreparedStatement up = DBConnection.getConnection().prepareStatement(update)) {
                up.setInt(1, roomNo);
                up.executeUpdate();
            }
            return "Check-Out Successful";

        } catch (SQLException e) { e.printStackTrace(); return "Error"; }
    }

    // ── DELETE ROOM ───────────────────────────────────────────
    String deleteRoom(int roomNo) {
        String sql = "DELETE FROM rooms WHERE room_no = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, roomNo);
            int rows = ps.executeUpdate();
            return rows > 0 ? "Room Deleted Successfully" : "Room Not Found";
        } catch (SQLException e) { e.printStackTrace(); return "Error"; }
    }
}