

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO {

    // ADD PRODUCT

    public void addProduct(Product product) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO products(name, price, quantity) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, product.getName());
            pst.setDouble(2, product.getPrice());
            pst.setInt(3, product.getQuantity());

            pst.executeUpdate();

            System.out.println("Product Added");

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // VIEW PRODUCTS

    public void viewProducts() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM products";

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                        + rs.getString("name") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("quantity")
                );
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // SEARCH PRODUCT

    public void searchProduct(int id) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM products WHERE id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                        + rs.getString("name") + " "
                        + rs.getDouble("price") + " "
                        + rs.getInt("quantity")
                );

            } else {

                System.out.println("Product Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // UPDATE PRODUCT

    public void updateProduct(Product product) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "UPDATE products SET name=?, price=?, quantity=? WHERE id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, product.getName());
            pst.setDouble(2, product.getPrice());
            pst.setInt(3, product.getQuantity());
            pst.setInt(4, product.getId());

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Updated");

            } else {

                System.out.println("Product Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // DELETE PRODUCT

    public void deleteProduct(int id) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "DELETE FROM products WHERE id=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Deleted");

            } else {

                System.out.println("Product Not Found");
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}