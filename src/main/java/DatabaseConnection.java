import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";

        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try (Connection con = DriverManager.getConnection(url, username, password)) {

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
