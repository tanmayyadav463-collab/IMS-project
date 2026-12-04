package ims.project.service;

import ims.project.db.DBConnection;
import ims.project.dao.ProductDAO;
import ims.project.dao.SaleDAO;
import ims.project.dao.SaleItemDAO;

import ims.project.model.Product;
import ims.project.model.Sale;
import ims.project.model.SaleItem;
import ims.project.util.IDGenerator;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class SaleService {

    private SaleDAO saleDAO;
    private SaleItemDAO saleItemDAO;
    private ProductDAO productDAO;

    public SaleService() {

        saleDAO = new SaleDAO();
        saleItemDAO = new SaleItemDAO();
        productDAO = new ProductDAO();
    }


    public boolean createSale(int saleId,
                              String customerName,
                              int productId,
                              int quantity,
                              double sellingPrice) {

        return createSale(
                customerName,
                productId,
                quantity,
                sellingPrice
        );
    }


    public boolean createSale(String customerName,
                              int productId,
                              int quantity,
                              double sellingPrice) {

    	// Commented For Newer Funcationality 
//        Product product =
//                productDAO.getProductById(productId);
//
//        if (product == null) {
//            System.out.println("Product not found.");
//            return false;
//        }
    	
    
        if (quantity <= 0) {
            System.out.println(
                    "Sale quantity must be greater than 0."
            );
            return false;
        }

        if (sellingPrice <= 0) {
            System.out.println("Invalid selling price.");
            return false;
        }
//
//        // IMPORTANT STOCK CHECK
//        if (product.getQuantity() < quantity) {
//
//            System.out.println("Insufficient stock.");
//
//            System.out.println(
//                    "Available stock: "
//                    + product.getQuantity()
//            );
//
//            return false;
//        }

        double totalAmount =
                quantity * sellingPrice;

        Sale sale = new Sale(
                customerName,
                LocalDate.now(),
                totalAmount
        );

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
            	
            	// NEWLY ADDED
            	Product product = productDAO.getProductByIdForUpdate(productId, con);

            	if (product == null) {
            	    throw new SQLException("Product not found.");
            	}

            	if (product.getQuantity() < quantity) {
            	    System.out.println("Insufficient stock. Available stock: "
            	            + product.getQuantity());
            	    con.rollback();
            	    return false;
            	}
            	
            	// NEWLY ENDED
            	
                String saleCode =
                        IDGenerator.generateSaleCode(con);

                sale.setSaleCode(saleCode);

                int generatedSaleId =
                        saleDAO.addSale(sale, con);

                if (generatedSaleId <= 0) {
                    throw new SQLException(
                            "Sale could not be created."
                    );
                }

                SaleItem item = new SaleItem(
                        generatedSaleId,
                        productId,
                        quantity,
                        sellingPrice
                );

                boolean itemCreated =
                        saleItemDAO.addSaleItem(item, con);

                if (!itemCreated) {
                    throw new SQLException(
                            "Sale item could not be created."
                    );
                }

                int remainingStock =
                        product.getQuantity() - quantity;

                product.setQuantity(remainingStock);

                boolean stockUpdated =
                        productDAO.updateProduct(product, con);

                if (!stockUpdated) {
                    throw new SQLException(
                            "Stock could not be updated."
                    );
                }

                con.commit();

                System.out.println("Sale completed successfully.");
                System.out.println("Sale Code: " + saleCode);

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println(
                        "Sale failed. Transaction rolled back."
                );
                e.printStackTrace();

                return false;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (Exception e) {

            System.out.println(
                    "Error while creating sale."
            );
            e.printStackTrace();

            return false;
        }
    }


    public ArrayList<Sale> getAllSales() {
        return saleDAO.getAllSales();
    }


    public ArrayList<SaleItem> getSaleItems(int saleId) {

        return saleItemDAO
                .getItemsBySaleId(saleId);
    }
}
