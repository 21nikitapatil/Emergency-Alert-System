import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Contact {
    public static void addContact(String name, String phone, String relation) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "INSERT INTO contacts (name, phone, relationship) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, phone);
            stmt.setString(3, relation);
            stmt.executeUpdate();
            System.out.println("✅ Contact added.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewContacts() {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM contacts";
            ResultSet rs = conn.prepareStatement(query).executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("name") + " (" +
                        rs.getString("relationship") + ") - " + rs.getString("phone"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}