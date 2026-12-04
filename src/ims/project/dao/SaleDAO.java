package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.Sale;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SaleDAO {

    // CREATE
    public int addSale(Sale sale) {

        try (Connection con = DBConnection.getConnection()) {
            return addSale(sale, con);
        } catch (Exception e) {

            System.out.println("Error while adding sale.");
            e.printStackTrace();

            return 0;
        }
    }

    public int addSale(Sale sale, Connection con)
            throws SQLException {

        String sql = """
        		INSERT INTO sales
				(sale_code, customer_name, sale_date, total_amount)
				VALUES (?, ?, ?, ?)	
        		""";

        try (
            PreparedStatement ps = con.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            )
        ) {

            ps.setString(1, sale.getSaleCode());
            ps.setString(2, sale.getCustomerName());

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            sale.getSaleDate()
                    )
            );

            ps.setDouble(4, sale.getTotalAmount());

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


    // READ - Get all sales
    public ArrayList<Sale> getAllSales() {

        ArrayList<Sale> saleList = new ArrayList<>();

        String sql = "SELECT * FROM sales";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Sale sale = new Sale();

                sale.setSaleId(
                        rs.getInt("sale_id")
                );

                sale.setCustomerName(
                        rs.getString("customer_name")
                );

                sale.setSaleCode(
                        rs.getString("sale_code")
                );

                sale.setSaleDate(
                        rs.getDate("sale_date")
                           .toLocalDate()
                );

                sale.setTotalAmount(
                        rs.getDouble("total_amount")
                );

                saleList.add(sale);
            }

        } catch (Exception e) {

            System.out.println("Error while fetching sales.");
            e.printStackTrace();
        }

        return saleList;
    }


    // READ - Get sale by ID
    public Sale getSaleById(int saleId) {

        String sql =
                "SELECT * FROM sales WHERE sale_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, saleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Sale sale = new Sale();

                sale.setSaleId(
                        rs.getInt("sale_id")
                );

                sale.setCustomerName(
                        rs.getString("customer_name")
                );

                sale.setSaleCode(
                        rs.getString("sale_code")
                );

                sale.setSaleDate(
                        rs.getDate("sale_date")
                           .toLocalDate()
                );

                sale.setTotalAmount(
                        rs.getDouble("total_amount")
                );

                return sale;
            }

        } catch (Exception e) {

            System.out.println("Error while fetching sale.");
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE
    public boolean updateSale(Sale sale) {

        String sql =
                "UPDATE sales SET " +
                "customer_name = ?, " +
                "sale_date = ?, " +
                "total_amount = ? " +
                "WHERE sale_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, sale.getCustomerName());

            ps.setDate(
                    2,
                    java.sql.Date.valueOf(
                            sale.getSaleDate()
                    )
            );

            ps.setDouble(3, sale.getTotalAmount());
            ps.setInt(4, sale.getSaleId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while updating sale.");
            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deleteSale(int saleId) {

        String sql =
                "DELETE FROM sales WHERE sale_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, saleId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while deleting sale.");
            e.printStackTrace();

            return false;
        }
    }
}
