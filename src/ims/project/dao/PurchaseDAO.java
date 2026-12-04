package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.Purchase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class PurchaseDAO {

    // CREATE
    public int addPurchase(Purchase purchase) {

        try (Connection con = DBConnection.getConnection()) {
            return addPurchase(purchase, con);
        } catch (Exception e) {

            System.out.println("Error while adding purchase.");
            e.printStackTrace();

            return 0;
        }
    }

    public int addPurchase(Purchase purchase, Connection con)
            throws SQLException {

        String sql = """
        		INSERT INTO purchases
				(purchase_code, supplier_id, purchase_date, total_amount)
				VALUES (?, ?, ?, ?)
        		""";
        		

        try (
            PreparedStatement ps = con.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            )
        ) {

            ps.setString(1, purchase.getPurchaseCode());
            ps.setInt(2, purchase.getSupplierId());
            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            purchase.getPurchaseDate()
                    )
            );
            ps.setDouble(4, purchase.getTotalAmount());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

            return 0;
        }
    }


    // READ - Get all purchases
    public ArrayList<Purchase> getAllPurchases() {

        ArrayList<Purchase> purchaseList = new ArrayList<>();

        String sql = "SELECT * FROM purchases";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Purchase purchase = new Purchase();

                purchase.setPurchaseId(
                        rs.getInt("purchase_id")
                );

                purchase.setSupplierId(
                        rs.getInt("supplier_id")
                );

                purchase.setPurchaseCode(
                        rs.getString("purchase_code")
                );

                purchase.setPurchaseDate(
                        rs.getDate("purchase_date")
                           .toLocalDate()
                );

                purchase.setTotalAmount(
                        rs.getDouble("total_amount")
                );

                purchaseList.add(purchase);
            }

        } catch (Exception e) {

            System.out.println("Error while fetching purchases.");
            e.printStackTrace();
        }

        return purchaseList;
    }


    // READ - Get purchase by ID
    public Purchase getPurchaseById(int purchaseId) {

        String sql =
                "SELECT * FROM purchases WHERE purchase_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, purchaseId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Purchase purchase = new Purchase();

                purchase.setPurchaseId(
                        rs.getInt("purchase_id")
                );

                purchase.setSupplierId(
                        rs.getInt("supplier_id")
                );

                purchase.setPurchaseCode(
                        rs.getString("purchase_code")
                );

                purchase.setPurchaseDate(
                        rs.getDate("purchase_date")
                           .toLocalDate()
                );

                purchase.setTotalAmount(
                        rs.getDouble("total_amount")
                );

                return purchase;
            }

        } catch (Exception e) {

            System.out.println("Error while fetching purchase.");
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE
    public boolean updatePurchase(Purchase purchase) {

        String sql =
                "UPDATE purchases SET " +
                "supplier_id = ?, " +
                "purchase_date = ?, " +
                "total_amount = ? " +
                "WHERE purchase_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, purchase.getSupplierId());

            ps.setDate(
                    2,
                    java.sql.Date.valueOf(
                            purchase.getPurchaseDate()
                    )
            );

            ps.setDouble(3, purchase.getTotalAmount());
            ps.setInt(4, purchase.getPurchaseId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while updating purchase.");
            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deletePurchase(int purchaseId) {

        String sql =
                "DELETE FROM purchases WHERE purchase_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, purchaseId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Error while deleting purchase."
            );

            e.printStackTrace();

            return false;
        }
    }
}
