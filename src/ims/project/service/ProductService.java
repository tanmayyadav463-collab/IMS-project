package ims.project.service;

import ims.project.dao.CategoryDAO;
import ims.project.dao.ProductDAO;
import ims.project.dao.SupplierDAO;

import ims.project.model.Product;

import java.util.ArrayList;

public class ProductService {

    private ProductDAO productDAO;
    private CategoryDAO categoryDAO;
    private SupplierDAO supplierDAO;

    public ProductService() {

        productDAO = new ProductDAO();
        categoryDAO = new CategoryDAO();
        supplierDAO = new SupplierDAO();
    }


    // Add Product
    public boolean addProduct(String productName,
                              int categoryId,
                              int supplierId,
                              double price,
                              int quantity) {

        if (productName == null ||
                productName.trim().isEmpty()) {

            System.out.println("Product name cannot be empty.");
            return false;
        }

        if (price <= 0) {
            System.out.println("Price must be greater than 0.");
            return false;
        }

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return false;
        }

        if (categoryDAO.getCategoryById(categoryId) == null) {
            System.out.println("Category does not exist.");
            return false;
        }

        if (supplierDAO.getSupplierById(supplierId) == null) {
            System.out.println("Supplier does not exist.");
            return false;
        }

        Product product = new Product(
                productName.trim(),
                categoryId,
                supplierId,
                price,
                quantity
        );

        return productDAO.addProduct(product);
    }


    // Get All Products
    public ArrayList<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }


    // Get Product By ID
    public Product getProductById(int productId) {

        if (productId <= 0) {
            System.out.println("Invalid product ID.");
            return null;
        }

        return productDAO.getProductById(productId);
    }


    // Update Product
    public boolean updateProduct(int productId,
                                 String productName,
                                 int categoryId,
                                 int supplierId,
                                 double price,
                                 int quantity) {

        Product product =
                productDAO.getProductById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        if (productName == null ||
                productName.trim().isEmpty()) {

            System.out.println("Product name cannot be empty.");
            return false;
        }

        if (price <= 0) {
            System.out.println("Invalid price.");
            return false;
        }

        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return false;
        }

        if (categoryDAO.getCategoryById(categoryId) == null) {
            System.out.println("Category does not exist.");
            return false;
        }

        if (supplierDAO.getSupplierById(supplierId) == null) {
            System.out.println("Supplier does not exist.");
            return false;
        }

        product.setProductName(productName.trim());
        product.setCategoryId(categoryId);
        product.setSupplierId(supplierId);
        product.setPrice(price);
        product.setQuantity(quantity);

        return productDAO.updateProduct(product);
    }


    // Delete Product
    public boolean deleteProduct(int productId) {

        Product product =
                productDAO.getProductById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return false;
        }

        return productDAO.deleteProduct(productId);
    }
}