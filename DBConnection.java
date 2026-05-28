import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Database URL
    static final String URL =
            "jdbc:mysql://localhost:3306/fitnessdb";

    // MySQL Username
    static final String USER = "root";

    // MySQL Password
    static final String PASSWORD = "Rakshi@123";

    public static Connection getConnection() {

        Connection con = null;

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            // Success Message
            System.out.println(
                    "Database Connected Successfully!"
            );

        }
        catch (Exception e) {

            System.out.println(
                    "Database Connection Failed!"
            );

            System.out.println(e);
        }

        return con;
    }
}