package dsa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String URL = "jdbc:postgresql://localhost:5432/logistics_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS products (" +
                    "product_id INT PRIMARY KEY, " +
                    "name VARCHAR(255) NOT NULL, " +
                    "category VARCHAR(255), " +
                    "price DOUBLE PRECISION, " +
                    "quantity INT, " +
                    "weight DOUBLE PRECISION" +
                    ")");
            stmt.execute("CREATE TABLE IF NOT EXISTS shipments (" +
                    "shipment_id INT PRIMARY KEY, " +
                    "customer_name VARCHAR(255) NOT NULL, " +
                    "product_name VARCHAR(255) NOT NULL, " +
                    "quantity INT, " +
                    "source_location VARCHAR(255), " +
                    "destination_location VARCHAR(255), " +
                    "status VARCHAR(100)" +
                    ")");
            System.out.println("PostgreSQL database tables initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Note: Database connection not established. Using in-memory mode. (" + e.getMessage() + ")");
        }
    }
}
