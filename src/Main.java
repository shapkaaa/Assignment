import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Используем настройки БД везде одинаковые
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASS = "Mansik28.";

    public static void main(String[] args) {
        // 1. ЗАПУСКАЕМ JSON СЕРВЕР В ФОНЕ
        startJsonServer();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("🚀 Система запущена!");
        System.out.println("🌐 JSON API доступно по адресу: http://localhost:8080/customers");

        while (running) {
            System.out.println("\n--- BANK MANAGEMENT SYSTEM ---");
            System.out.println("1 - Добавить клиента");
            System.out.println("2 - Показать всех (Консоль)");
            System.out.println("3 - Обновить имя");
            System.out.println("4 - Удалить клиента");
            System.out.println("0 - Выход");
            System.out.print("Выбор: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> addCustomer(scanner);
                    case 2 -> showCustomers();
                    case 3 -> updateCustomer(scanner);
                    case 4 -> deleteCustomer(scanner);
                    case 0 -> running = false;
                    default -> System.out.println("❌ Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // --- ЛОГИКА JSON СЕРВЕРА ---
    private static void startJsonServer() {
        new Thread(() -> {
            try {
                HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
                server.createContext("/customers", (exchange) -> {
                    StringBuilder tableRows = new StringBuilder();

                    // Тянем данные с JOIN, чтобы было видно и клиента, и его счет
                    String sql = "SELECT c.name, b.account_number, b.account_type, b.balance " +
                            "FROM customers c " +
                            "JOIN bank_accounts b ON c.id = b.customer_id " +
                            "ORDER BY b.balance DESC";

                    try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                         Statement st = conn.createStatement();
                         ResultSet rs = st.executeQuery(sql)) {

                        while (rs.next()) {
                            String typeClass = rs.getString("account_type").toLowerCase();
                            tableRows.append("<tr>")
                                    .append("<td>").append(rs.getString("name")).append("</td>")
                                    .append("<td><span class='acc-number'>").append(rs.getString("account_number")).append("</span></td>")
                                    .append("<td><span class='badge ").append(typeClass).append("'>").append(rs.getString("account_type")).append("</span></td>")
                                    .append("<td class='amount'>$").append(String.format("%.2f", rs.getDouble("balance"))).append("</td>")
                                    .append("</tr>");
                        }
                    } catch (SQLException e) { e.printStackTrace(); }

                    // HTML + CSS дизайн
                    String html = "<!DOCTYPE html><html><head><meta charset='UTF-8'>" +
                            "<style>" +
                            "  :root { --bg: #0f172a; --card: #1e293b; --text: #f8fafc; --primary: #38bdf8; --accent: #22c55e; }" +
                            "  body { background: var(--bg); color: var(--text); font-family: 'Segoe UI', sans-serif; margin: 0; padding: 40px; display: flex; justify-content: center; }" +
                            "  .container { width: 100%; max-width: 900px; background: var(--card); padding: 30px; border-radius: 20px; box-shadow: 0 20px 50px rgba(0,0,0,0.3); border: 1px solid #334155; }" +
                            "  .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; border-bottom: 1px solid #334155; padding-bottom: 20px; }" +
                            "  h1 { margin: 0; color: var(--primary); font-size: 24px; letter-spacing: 1px; }" +
                            "  table { width: 100%; border-collapse: collapse; }" +
                            "  th { text-align: left; color: #94a3b8; font-size: 12px; text-transform: uppercase; padding: 15px; border-bottom: 2px solid #334155; }" +
                            "  td { padding: 18px 15px; border-bottom: 1px solid #334155; font-size: 15px; }" +
                            "  .acc-number { font-family: 'Courier New', monospace; color: #cbd5e1; background: #0f172a; padding: 4px 8px; border-radius: 6px; }" +
                            "  .amount { text-align: right; font-weight: bold; color: var(--accent); font-size: 18px; }" +
                            "  .badge { padding: 4px 10px; border-radius: 12px; font-size: 11px; font-weight: bold; }" +
                            "  .savings { background: rgba(34, 197, 94, 0.2); color: #4ade80; }" +
                            "  .checking { background: rgba(56, 189, 248, 0.2); color: #7dd3fc; }" +
                            "  .credit { background: rgba(244, 63, 94, 0.2); color: #fb7185; }" +
                            "  tr:hover { background: rgba(255,255,255,0.03); transition: 0.3s; }" +
                            "  .status-dot { width: 8px; height: 8px; background: var(--accent); border-radius: 50%; display: inline-block; margin-right: 10px; }" +
                            "</style></head><body>" +
                            "<div class='container'>" +
                            "  <div class='header'><h1><span class='status-dot'></span>Online Banking System</h1><div>v1.0.4</div></div>" +
                            "  <table><thead><tr><th>Client Name</th><th>Account Number</th><th>Type</th><th style='text-align:right'>Current Balance</th></tr></thead>" +
                            "  <tbody>" + tableRows.toString() + "</tbody></table>" +
                            "</div></body></html>";

                    byte[] bytes = html.getBytes("UTF-8");
                    exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                    exchange.sendResponseHeaders(200, bytes.length);
                    try (OutputStream os = exchange.getResponseBody()) { os.write(bytes); }
                });
                server.start();
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    // --- МЕТОДЫ РАБОТЫ С БД ---
    static void addCustomer(Scanner scanner) {
        System.out.print("Введите имя клиента: ");
        String name = scanner.nextLine();

        // Твой Билдер (исправленный .name())
        Customer customer = new Customer.Builder()
                .name(name)
                .build();

        String sql = "INSERT INTO customers (name) VALUES (?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.executeUpdate();
            System.out.println("✅ Клиент успешно добавлен!");
        } catch (SQLException e) {
            System.out.println("❌ Ошибка БД: " + e.getMessage());
        }
    }

    static void showCustomers() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM customers")) {
            System.out.println("\nID | NAME");
            System.out.println("----------");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Ошибка БД: " + e.getMessage());
        }
    }

    static void updateCustomer(Scanner scanner) {
        System.out.print("ID клиента для изменения: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Новое имя: ");
        String name = scanner.nextLine();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement("UPDATE customers SET name = ? WHERE id = ?")) {
            pstmt.setString(1, name);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("✅ Имя обновлено!");
        } catch (SQLException e) {
            System.out.println("❌ Ошибка: " + e.getMessage());
        }
    }

    static void deleteCustomer(Scanner scanner) {
        System.out.print("ID клиента для удаления: ");
        int id = Integer.parseInt(scanner.nextLine());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM customers WHERE id = ?")) {
            pstmt.setInt(1, id);
            if (pstmt.executeUpdate() > 0) System.out.println("✅ Удалено!");
            else System.out.println("❓ Клиент не найден.");
        } catch (SQLException e) {
            System.out.println("❌ Ошибка: " + e.getMessage());
        }
    }
}