package enrollment.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Centralised MySQL connection helper for phpMyAdmin-hosted DB.
 * Default XAMPP credentials: user=root, password=(empty).
 */
public final class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/aveneer_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private DBConnection() {}

    public static Connection get() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null,
                    "MySQL Connector/J library not found.\n"
                  + "Add mysql-connector-j to the project's libraries.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Cannot connect to MySQL.\n"
                  + "Make sure XAMPP/MySQL is running and aveneer_db exists.\n\n"
                  + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }
}
