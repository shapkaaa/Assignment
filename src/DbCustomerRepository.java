import java.sql.*;

public class DbCustomerRepository implements CustomerRepository<String> {
    // Весь остальной код внутри остается таким же, как был
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASS = "Mansik28.";

    @Override
    public void save(String name) throws Exception {
        String sql = "INSERT INTO customers(name) VALUES (?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        }
    }
}