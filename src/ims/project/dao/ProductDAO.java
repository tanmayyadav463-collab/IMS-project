package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {

    // CREATE
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products " +
                     "(product_name, category_id, supplier_id, price, quantity) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getCategoryId());
            ps.setInt(3, product.getSupplierId());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getQuantity());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while adding product.");
            e.printStackTrace();

            return false;
        }
    }


    // READ - Get all products
    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> productList = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Product product = new Product();

                product.setProductId(
                        rs.getInt("product_id")
                );

                product.setProductName(
                        rs.getString("product_name")
                );

                product.setCategoryId(
                        rs.getInt("category_id")
                );

                product.setSupplierId(
                        rs.getInt("supplier_id")
                );

                product.setPrice(
                        rs.getDouble("price")
                );

                product.setQuantity(
                        rs.getInt("quantity")
                );

                productList.add(product);
            }

        } catch (Exception e) {

            System.out.println("Error while fetching products.");
            e.printStackTrace();
        }

        return productList;
    }


    // READ - Get product by ID
    public Product getProductById(int productId) {

        String sql =
                "SELECT * FROM products WHERE product_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Product product = new Product();

                product.setProductId(
                        rs.getInt("product_id")
                );

                product.setProductName(
                        rs.getString("product_name")
                );

                product.setCategoryId(
                        rs.getInt("category_id")
                );

                product.setSupplierId(
                        rs.getInt("supplier_id")
                );

                product.setPrice(
                        rs.getDouble("price")
                );

                product.setQuantity(
                        rs.getInt("quantity")
                );

                return product;
            }

        } catch (Exception e) {

            System.out.println("Error while fetching product.");
            e.printStackTrace();
        }

        return null;
    }


    public Product getProductByIdForUpdate(int productId, Connection con)
            throws SQLException {
        String sql = "SELECT * FROM products WHERE product_id = ? FOR UPDATE";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                Product product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setCategoryId(rs.getInt("category_id"));
                product.setSupplierId(rs.getInt("supplier_id"));
                product.setPrice(rs.getDouble("price"));
                product.setQuantity(rs.getInt("quantity"));
                return product;
            }
        }
    }
    
    // UPDATE
    public boolean updateProduct(Product product) {

        String sql =
                "UPDATE products SET " +
                "product_name = ?, " +
                "category_id = ?, " +
                "supplier_id = ?, " +
                "price = ?, " +
                "quantity = ? " +
                "WHERE product_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getCategoryId());
            ps.setInt(3, product.getSupplierId());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getQuantity());
            ps.setInt(6, product.getProductId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while updating product.");
            e.printStackTrace();

            return false;
        }
    }

    public boolean updateProduct(Product product,
                                 Connection con)
            throws SQLException {

        String sql =
                "UPDATE products SET " +
                "product_name = ?, " +
                "category_id = ?, " +
                "supplier_id = ?, " +
                "price = ?, " +
                "quantity = ? " +
                "WHERE product_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getCategoryId());
            ps.setInt(3, product.getSupplierId());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getQuantity());
            ps.setInt(6, product.getProductId());

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }


    // DELETE
    public boolean deleteProduct(int productId) {

        String sql =
                "DELETE FROM products WHERE product_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while deleting product.");
            e.printStackTrace();

            return false;
        }
    }
}
