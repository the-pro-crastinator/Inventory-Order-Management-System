
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProductReader {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String query = "SELECT *\n" + //
                        "FROM products\n" + //
                        "WHERE price > 2000;";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query)
        ) {

            while (rs.next()) {

                System.out.println(
                    rs.getInt("product_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getBigDecimal("price") + " | " +
                    rs.getInt("stock_quantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
