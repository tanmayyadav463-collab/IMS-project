package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.PurchaseItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PurchaseItemDAO {

    // CREATE
    public boolean addPurchaseItem(PurchaseItem item) {

        String sql = "INSERT INTO purchase_items " +
                     "(purchase_id, product_id, quantity, price) " +
                     "VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, item.getPurchaseId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while adding purchase item."
            );

            e.printStackTrace();

            return false;
        }
    }

    public boolean addPurchaseItem(PurchaseItem item,
                                   Connection con)
            throws SQLException {

        String sql = "INSERT INTO purchase_items " +
                     "(purchase_id, product_id, quantity, price) " +
                     "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getPurchaseId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            int rows = ps.executeUpdate();

            return rows > 0;
        }
    }


    // READ - Get all purchase items
    public ArrayList<PurchaseItem> getAllPurchaseItems() {

        ArrayList<PurchaseItem> itemList = new ArrayList<>();

        String sql = "SELECT * FROM purchase_items";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                PurchaseItem item = new PurchaseItem();

                item.setPurchaseItemId(
                        rs.getInt("purchase_item_id")
                );

                item.setPurchaseId(
                        rs.getInt("purchase_id")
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
                    "Error while fetching purchase items."
            );

            e.printStackTrace();
        }

        return itemList;
    }


    // READ - Get items by Purchase ID
    public ArrayList<PurchaseItem> getItemsByPurchaseId(
            int purchaseId) {

        ArrayList<PurchaseItem> itemList = new ArrayList<>();

        String sql =
                "SELECT * FROM purchase_items " +
                "WHERE purchase_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, purchaseId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                PurchaseItem item = new PurchaseItem();

                item.setPurchaseItemId(
                        rs.getInt("purchase_item_id")
                );

                item.setPurchaseId(
                        rs.getInt("purchase_id")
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
                    "Error while fetching purchase items."
            );

            e.printStackTrace();
        }

        return itemList;
    }


    // UPDATE
    public boolean updatePurchaseItem(PurchaseItem item) {

        String sql =
                "UPDATE purchase_items SET " +
                "purchase_id = ?, " +
                "product_id = ?, " +
                "quantity = ?, " +
                "price = ? " +
                "WHERE purchase_item_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, item.getPurchaseId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());
            ps.setInt(5, item.getPurchaseItemId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while updating purchase item."
            );

            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deletePurchaseItem(int purchaseItemId) {

        String sql =
                "DELETE FROM purchase_items " +
                "WHERE purchase_item_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, purchaseItemId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while deleting purchase item."
            );

            e.printStackTrace();

            return false;
        }
    }
}
