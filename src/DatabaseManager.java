import java.sql.*;

public class DatabaseManager {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/studentdb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Mansik28";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void addStudent(String name, int age, double gpa) {
        String sql = "INSERT INTO customers(name, id) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setDouble(3, gpa);
            ps.executeUpdate();

            System.out.println("Student added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void getStudents() {
        String sql = "SELECT * FROM customers";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getDouble("gpa")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

}