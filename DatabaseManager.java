import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USERNAME = "root";
    // Change according to your MySQL password
    private static final String PASSWORD = "root";

    private DatabaseManager() {
    }

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );
            System.out.println("\n================================");
            System.out.println(" JDBC Connection Successful");
            System.out.println(" Connected to studentdb");
            System.out.println("================================\n");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed.");
            System.out.println(e.getMessage());
        }
        return connection;
    }
}
