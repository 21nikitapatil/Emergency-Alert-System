import java.sql.Connection;
import java.sql.PreparedStatement;

public class Alert {
    public static void sendAlert(String location, String message) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO alerts (location, message) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, location);
            stmt.setString(2, message);
            stmt.executeUpdate();
            System.out.println("🚨 Emergency alert sent and logged!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}