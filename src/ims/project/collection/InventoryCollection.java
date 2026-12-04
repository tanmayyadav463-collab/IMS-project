package ims.project.collection;

import ims.project.model.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Comparator;

public class InventoryCollection {

    private final List<Product> products;

   
    public InventoryCollection(List<Product> products) {
        this.products = new ArrayList<>(products);
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
    
    public Product findById(int productId) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }

    public List<Product> searchByName(String name) {
        List<Product> matches = new ArrayList<>();

        if (name == null || name.trim().isEmpty()) {
            return matches;
        }

        String searchText = name.trim().toLowerCase(Locale.ROOT);

        for (Product product : products) {
            if (product.getProductName()
                    .toLowerCase(Locale.ROOT)
                    .contains(searchText)) {
                matches.add(product);
            }
        }

        return matches;
    }
    
    public List<Product> getLowStockProducts(int threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException(
                    "Stock threshold cannot be negative.");
        }

        List<Product> lowStock = new ArrayList<>();

        for (Product product : products) {
            if (product.getQuantity() <= threshold) {
                lowStock.add(product);
            }
        }

        return lowStock;
    }
    
    public List<Product> sortByQuantity(boolean ascending) {
        List<Product> sorted = new ArrayList<>(products);

        Comparator<Product> order =
                Comparator.comparingInt(Product::getQuantity);

        if (!ascending) {
            order = order.reversed();
        }

        sorted.sort(order);
        return sorted;
    }

    public List<Product> sortByPrice(boolean ascending) {
        List<Product> sorted = new ArrayList<>(products);

        Comparator<Product> order =
                Comparator.comparingDouble(Product::getPrice);

        if (!ascending) {
            order = order.reversed();
        }

        sorted.sort(order);
        return sorted;
    }
    
}