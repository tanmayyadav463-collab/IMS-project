package ims.project.service;

import ims.project.dao.SupplierDAO;
import ims.project.model.Supplier;

import java.util.ArrayList;

public class SupplierService {

    private SupplierDAO supplierDAO;

    public SupplierService() {
        supplierDAO = new SupplierDAO();
    }


    // Add Supplier
    public boolean addSupplier(String name,
                               String phone,
                               String email,
                               String address) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Supplier name cannot be empty.");
            return false;
        }

        Supplier supplier = new Supplier(
                name.trim(),
                phone,
                email,
                address
        );

        return supplierDAO.addSupplier(supplier);
    }


    // Get All Suppliers
    public ArrayList<Supplier> getAllSuppliers() {
        return supplierDAO.getAllSuppliers();
    }


    // Get Supplier By ID
    public Supplier getSupplierById(int supplierId) {

        if (supplierId <= 0) {
            System.out.println("Invalid supplier ID.");
            return null;
        }

        return supplierDAO.getSupplierById(supplierId);
    }


    // Update Supplier
    public boolean updateSupplier(int supplierId,
                                  String name,
                                  String phone,
                                  String email,
                                  String address) {

        Supplier supplier =
                supplierDAO.getSupplierById(supplierId);

        if (supplier == null) {
            System.out.println("Supplier not found.");
            return false;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Supplier name cannot be empty.");
            return false;
        }

        supplier.setSupplierName(name.trim());
        supplier.setPhone(phone);
        supplier.setEmail(email);
        supplier.setAddress(address);

        return supplierDAO.updateSupplier(supplier);
    }


    // Delete Supplier
    public boolean deleteSupplier(int supplierId) {

        Supplier supplier =
                supplierDAO.getSupplierById(supplierId);

        if (supplier == null) {
            System.out.println("Supplier not found.");
            return false;
        }

        return supplierDAO.deleteSupplier(supplierId);
    }
}