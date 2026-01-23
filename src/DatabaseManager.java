import java.sql.*;

public class DatabaseManager {

    private static final String URL = "jdbc:postgresql://localhost:5432/bankdb";
    private static final String USER = "postgres"; // твой логин в Postgres
    private static final String PASSWORD = "1234"; // твой пароль в Postgres

    // соединение с БД
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // CREATE
    public static void addCustomer(String name, int age) {
        String sql = "INSERT INTO customers(name) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.executeUpdate();
            System.out.println("Added customer: " + name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public static void getCustomers() {
        String sql = "SELECT * FROM customers";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("=== Customers ===");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateCustomer(int id, String newName, int newAge) {
        String sql = "UPDATE customers SET name = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newName);
            stmt.setInt(2, newAge);
            stmt.setInt(3, id);
            stmt.executeUpdate();
            System.out.println("Updated customer id=" + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteCustomer(int id) {
        String sql = "DELETE FROM customers WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Deleted customer id=" + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

