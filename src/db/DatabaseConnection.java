package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/company_retailer";
    private static final String USER = "root";          // <-- change if needed
    private static final String PASSWORD = "mysql";  // <-- change if needed

    private static Connection conn;

    private DatabaseConnection() {
        // prevent instantiation
    }

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                // Load MySQL driver (optional for modern JDBC, but safe)
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Put mysql-connector-j jar in lib/ and add it to referenced libraries.");
            throw new RuntimeException("Database driver not found", e);
        } catch (SQLException e) {
            System.err.println("Failed to connect to database. Check URL/username/password and that MySQL is running.");
            throw new RuntimeException("Database connection failed", e);
        }
        return conn;
    }

    public static void close() {
        if (conn != null) {
            try {
                if (!conn.isClosed()) conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            } finally {
                conn = null;
            }
        }
    }
}
