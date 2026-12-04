package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.Supplier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SupplierDAO {

    // CREATE
    public boolean addSupplier(Supplier supplier) {

        String sql = "INSERT INTO suppliers " +
                     "(supplier_name, phone, email, address) " +
                     "VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, supplier.getSupplierName());
            ps.setString(2, supplier.getPhone());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getAddress());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while adding supplier.");
            e.printStackTrace();

            return false;
        }
    }


    // READ - Get all suppliers
    public ArrayList<Supplier> getAllSuppliers() {

        ArrayList<Supplier> supplierList = new ArrayList<>();

        String sql = "SELECT * FROM suppliers";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Supplier supplier = new Supplier();

                supplier.setSupplierId(
                        rs.getInt("supplier_id")
                );

                supplier.setSupplierName(
                        rs.getString("supplier_name")
                );

                supplier.setPhone(
                        rs.getString("phone")
                );

                supplier.setEmail(
                        rs.getString("email")
                );

                supplier.setAddress(
                        rs.getString("address")
                );

                supplierList.add(supplier);
            }

        } catch (Exception e) {

            System.out.println("Error while fetching suppliers.");
            e.printStackTrace();
        }

        return supplierList;
    }


    // READ - Get supplier by ID
    public Supplier getSupplierById(int supplierId) {

        String sql =
                "SELECT * FROM suppliers WHERE supplier_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, supplierId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Supplier supplier = new Supplier();

                supplier.setSupplierId(
                        rs.getInt("supplier_id")
                );

                supplier.setSupplierName(
                        rs.getString("supplier_name")
                );

                supplier.setPhone(
                        rs.getString("phone")
                );

                supplier.setEmail(
                        rs.getString("email")
                );

                supplier.setAddress(
                        rs.getString("address")
                );

                return supplier;
            }

        } catch (Exception e) {

            System.out.println("Error while fetching supplier.");
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE
    public boolean updateSupplier(Supplier supplier) {

        String sql =
                "UPDATE suppliers SET " +
                "supplier_name = ?, " +
                "phone = ?, " +
                "email = ?, " +
                "address = ? " +
                "WHERE supplier_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, supplier.getSupplierName());
            ps.setString(2, supplier.getPhone());
            ps.setString(3, supplier.getEmail());
            ps.setString(4, supplier.getAddress());
            ps.setInt(5, supplier.getSupplierId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while updating supplier.");
            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deleteSupplier(int supplierId) {

        String sql =
                "DELETE FROM suppliers WHERE supplier_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, supplierId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while deleting supplier.");
            e.printStackTrace();

            return false;
        }
    }
}