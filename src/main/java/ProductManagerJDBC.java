
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductManagerJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try (Connection con = DriverManager.getConnection(url, username, password)) {

            // INSERT
            String insertQuery = "INSERT INTO products VALUES (?, ?, ?, ?)";

            try (PreparedStatement pstmt = con.prepareStatement(insertQuery)) {

                pstmt.setInt(1, 105);
                pstmt.setString(2, "Webcam");
                pstmt.setBigDecimal(3, new java.math.BigDecimal("3000.00"));
                pstmt.setInt(4, 15);

                int rows = pstmt.executeUpdate();

                System.out.println("Inserted rows: " + rows);
            }

            // UPDATE
            String updateQuery =
                "UPDATE products SET price = ? WHERE product_id = ?";

            try (PreparedStatement pstmt = con.prepareStatement(updateQuery)) {

                pstmt.setBigDecimal(1, new java.math.BigDecimal("3500.00"));
                pstmt.setInt(2, 105);

                int rows = pstmt.executeUpdate();

                System.out.println("Updated rows: " + rows);
            }

            // DELETE
            String deleteQuery =
                "DELETE FROM products WHERE product_id = ?";

            try (PreparedStatement pstmt = con.prepareStatement(deleteQuery)) {

                pstmt.setInt(1, 105);

                int rows = pstmt.executeUpdate();

                System.out.println("Deleted rows: " + rows);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
