package ims.project.service;

import ims.project.db.DBConnection;
import ims.project.dao.ProductDAO;
import ims.project.dao.PurchaseDAO;
import ims.project.dao.PurchaseItemDAO;
import ims.project.dao.SupplierDAO;

import ims.project.model.Product;
import ims.project.model.Purchase;
import ims.project.model.PurchaseItem;
import ims.project.util.IDGenerator;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class PurchaseService {

    private PurchaseDAO purchaseDAO;
    private PurchaseItemDAO purchaseItemDAO;
    private ProductDAO productDAO;
    private SupplierDAO supplierDAO;

    public PurchaseService() {

        purchaseDAO = new PurchaseDAO();
        purchaseItemDAO = new PurchaseItemDAO();
        productDAO = new ProductDAO();
        supplierDAO = new SupplierDAO();
    }


    public boolean createPurchase(int purchaseId,
                                  int supplierId,
                                  int productId,
                                  int quantity,
                                  double purchasePrice) {

        return createPurchase(
                supplierId,
                productId,
                quantity,
                purchasePrice
        );
    }


    public boolean createPurchase(int supplierId,
                                  int productId,
                                  int quantity,
                                  double purchasePrice) {

        if (supplierDAO.getSupplierById(supplierId) == null) {
            System.out.println("Supplier not found.");
            return false;
        }

//        Product product =
//                productDAO.getProductById(productId);
//
//        if (product == null) {
//            System.out.println("Product not found.");
//            return false;
//        }

        if (quantity <= 0) {
            System.out.println(
                    "Purchase quantity must be greater than 0."
            );
            return false;
        }

        if (purchasePrice <= 0) {
            System.out.println("Invalid purchase price.");
            return false;
        }

        double totalAmount =
                quantity * purchasePrice;

        Purchase purchase = new Purchase(
                supplierId,
                LocalDate.now(),
                totalAmount
        );

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
            	
            	Product product = productDAO.getProductByIdForUpdate(productId, con);

            	if (product == null) {
            	    throw new SQLException("Product not found.");
            	}

            	if (product.getQuantity() > Integer.MAX_VALUE - quantity) {
            	    throw new SQLException("Stock quantity would overflow.");
            	}
            	
            	
                String purchaseCode =
                        IDGenerator.generatePurchaseCode(con);

                purchase.setPurchaseCode(purchaseCode);

                int generatedPurchaseId =
                        purchaseDAO.addPurchase(purchase, con);

                if (generatedPurchaseId <= 0) {
                    throw new SQLException(
                            "Purchase could not be created."
                    );
                }

                PurchaseItem item = new PurchaseItem(
                        generatedPurchaseId,
                        productId,
                        quantity,
                        purchasePrice
                );

                boolean itemCreated =
                        purchaseItemDAO.addPurchaseItem(item, con);

                if (!itemCreated) {
                    throw new SQLException(
                            "Purchase item could not be created."
                    );
                }

                int newQuantity =
                        product.getQuantity() + quantity;

                product.setQuantity(newQuantity);

                boolean stockUpdated =
                        productDAO.updateProduct(product, con);

                if (!stockUpdated) {
                    throw new SQLException(
                            "Stock could not be updated."
                    );
                }

                con.commit();

                System.out.println(
                        "Purchase completed successfully."
                );
                System.out.println(
                        "Purchase Code: " + purchaseCode
                );
                System.out.println(
                        "Stock increased successfully."
                );

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println(
                        "Purchase failed. Transaction rolled back."
                );
                e.printStackTrace();

                return false;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (Exception e) {

            System.out.println(
                    "Error while creating purchase."
            );
            e.printStackTrace();

            return false;
        }
    }


    public ArrayList<Purchase> getAllPurchases() {
        return purchaseDAO.getAllPurchases();
    }


    public ArrayList<PurchaseItem> getPurchaseItems(
            int purchaseId) {

        return purchaseItemDAO
                .getItemsByPurchaseId(purchaseId);
    }
}
