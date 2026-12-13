package placement.database;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Creates MySQL connections using config.properties or environment variables. */
public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/campus_placement_db?useSSL=false&serverTimezone=UTC";

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (FileInputStream input = new FileInputStream("config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            // Optional file. Environment variables and defaults are used instead.
        }
        return properties;
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = loadProperties();
        String url = value("DB_URL", properties.getProperty("db.url", DEFAULT_URL));
        String user = value("DB_USER", properties.getProperty("db.user", "root"));
        String password = value("DB_PASSWORD", properties.getProperty("db.password", ""));
        return DriverManager.getConnection(url, user, password);
    }

    private static String value(String environmentKey, String fallback) {
        String environmentValue = System.getenv(environmentKey);
        return environmentValue == null || environmentValue.trim().isEmpty()
                ? fallback : environmentValue;
    }

    public static boolean testConnection() {
        try (Connection connection = getConnection()) {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return false;
        }
    }
}
