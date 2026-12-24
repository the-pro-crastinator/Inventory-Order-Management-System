
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductSearch {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String query = "SELECT * FROM products WHERE name = ?";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pstmt = con.prepareStatement(query)
        ) {

            pstmt.setString(1, "Gaming Mouse");

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getBigDecimal("price") + " | " +
                        rs.getInt("stock_quantity")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
