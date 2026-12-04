package ims.project.service;

import ims.project.collection.InventoryCollection;
import ims.project.dao.ProductDAO;
import ims.project.model.Product;
import java.util.List;

public class InventoryService {

    private final ProductDAO productDAO = new ProductDAO();

    private InventoryCollection loadInventory() {
        return new InventoryCollection(productDAO.getAllProducts());
    }

    public List<Product> getAllProducts() {
        return loadInventory().getProducts();
    }

    public Product findById(int productId) {
        return loadInventory().findById(productId);
    }

    public List<Product> searchByName(String name) {
        return loadInventory().searchByName(name);
    }

    public List<Product> getLowStockProducts(int threshold) {
        return loadInventory().getLowStockProducts(threshold);
    }

    public List<Product> sortByQuantity(boolean ascending) {
        return loadInventory().sortByQuantity(ascending);
    }

    public List<Product> sortByPrice(boolean ascending) {
        return loadInventory().sortByPrice(ascending);
    }
}