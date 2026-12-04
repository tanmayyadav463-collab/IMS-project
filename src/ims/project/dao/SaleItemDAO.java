package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.SaleItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SaleItemDAO {

    // CREATE
    public boolean addSaleItem(SaleItem item) {

        String sql = "INSERT INTO sale_items " +
                     "(sale_id, product_id, quantity, price) " +
                     "VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, item.getSaleId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while adding sale item."
            );

            e.printStackTrace();

            return false;
        }
    }

    public boolean addSaleItem(SaleItem item,
                               Connection con)
            throws SQLException {

        String sql = "INSERT INTO sale_items " +
                     "(sale_id, product_id, quantity, price) " +
                     "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getSaleId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }


    // READ - Get all sale items
    public ArrayList<SaleItem> getAllSaleItems() {

        ArrayList<SaleItem> itemList = new ArrayList<>();

        String sql = "SELECT * FROM sale_items";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                SaleItem item = new SaleItem();

                item.setSaleItemId(
                        rs.getInt("sale_item_id")
                );

                item.setSaleId(
                        rs.getInt("sale_id")
                );

                item.setProductId(
                        rs.getInt("product_id")
                );

                item.setQuantity(
                        rs.getInt("quantity")
                );

                item.setPrice(
                        rs.getDouble("price")
                );

                itemList.add(item);
            }

        } catch (Exception e) {

            System.out.println(
                    "Error while fetching sale items."
            );

            e.printStackTrace();
        }

        return itemList;
    }


    // READ - Get items by Sale ID
    public ArrayList<SaleItem> getItemsBySaleId(int saleId) {

        ArrayList<SaleItem> itemList = new ArrayList<>();

        String sql =
                "SELECT * FROM sale_items " +
                "WHERE sale_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, saleId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                SaleItem item = new SaleItem();

                item.setSaleItemId(
                        rs.getInt("sale_item_id")
                );

                item.setSaleId(
                        rs.getInt("sale_id")
                );

                item.setProductId(
                        rs.getInt("product_id")
                );

                item.setQuantity(
                        rs.getInt("quantity")
                );

                item.setPrice(
                        rs.getDouble("price")
                );

                itemList.add(item);
            }

        } catch (Exception e) {

            System.out.println(
                    "Error while fetching sale items."
            );

            e.printStackTrace();
        }

        return itemList;
    }


    // UPDATE
    public boolean updateSaleItem(SaleItem item) {

        String sql =
                "UPDATE sale_items SET " +
                "sale_id = ?, " +
                "product_id = ?, " +
                "quantity = ?, " +
                "price = ? " +
                "WHERE sale_item_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, item.getSaleId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());
            ps.setInt(5, item.getSaleItemId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while updating sale item."
            );

            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deleteSaleItem(int saleItemId) {

        String sql =
                "DELETE FROM sale_items " +
                "WHERE sale_item_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, saleItemId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while deleting sale item."
            );

            e.printStackTrace();

            return false;
        }
    }
}
