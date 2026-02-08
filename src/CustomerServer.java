import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerServer {
    // Твои настройки БД
    private static final String URL = "jdbc:postgresql://localhost:5432/bankdb";
    private static final String USER = "postgres";
    private static final String PASS = "Mansik28.";

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/customers", (exchange) -> {
            List<String> customersJson = new ArrayList<>();

            // 1. Просто лезем в базу и забираем данные
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT c.name, b.account_number, b.balance " +
                         "FROM customers c " +
                         "JOIN bank_accounts b ON c.id = b.customer_id")) {

                while (rs.next()) {
                    // Формируем кусочек JSON вручную
                    String item = String.format("{\"name\":\"%s\", \"account\":\"%s\", \"balance\":%.2f}",
                            rs.getString("name"),
                            rs.getString("account_number"),
                            rs.getDouble("balance"));
                    customersJson.add(item);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            // 2. Склеиваем всё в один JSON-массив
            String response = "[" + String.join(",", customersJson) + "]";

            // 3. Отправляем клиенту
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            byte[] bytes = response.getBytes("UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        System.out.println("🚀 Сервер запущен! Заходи сюда: http://localhost:8080/customers");
        server.start();
    }
}