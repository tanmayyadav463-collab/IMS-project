//package ims.project.main;
//
//import java.util.Scanner;
//import java.util.List;
//import java.sql.Connection;
//import java.sql.SQLException;
//import ims.project.model.Product;
//import ims.project.service.InventoryService;
//import ims.project.model.Purchase;
//import ims.project.model.Sale;
//import ims.project.model.Supplier;
//import ims.project.service.CategoryService;
//import ims.project.service.ProductService;
//import ims.project.service.PurchaseService;
//import ims.project.service.SaleService;
//import ims.project.service.SupplierService;
//
//import ims.project.db.DBConnection;
//import ims.project.db.DatabaseInitializer;
//
//public class IMS_Main {
//
//    private static final Scanner sc = new Scanner(System.in);
//    private static final ProductService productService = new ProductService();
//    private static final CategoryService categoryService = new CategoryService();
//    private static final SupplierService supplierService = new SupplierService();
//    private static final PurchaseService purchaseService = new PurchaseService();
//    private static final SaleService saleService = new SaleService();
//    private static final InventoryService inventoryService = new InventoryService();
//
//    private static int readInt(String prompt) {
//        while (true) {
//            System.out.print(prompt);
//            try {
//                return Integer.parseInt(sc.nextLine().trim());
//            } catch (NumberFormatException e) {
//                System.out.println("Please enter a whole number.");
//            }
//        }
//    }
//
//    private static double readDouble(String prompt) {
//        while (true) {
//            System.out.print(prompt);
//            try {
//                double value = Double.parseDouble(sc.nextLine().trim());
//                if (Double.isFinite(value)) return value;
//            } catch (NumberFormatException e) {
//                // Invalid input is reported below.
//            }
//            System.out.println("Please enter a valid number.");
//        }
//    }
//
//    private static String readText(String prompt) {
//        System.out.print(prompt);
//        return sc.nextLine().trim();
//    }
//
//    private static String readRequiredText(String prompt) {
//        while (true) {
//            String value = readText(prompt);
//            if (!value.isEmpty()) return value;
//            System.out.println("This field cannot be empty.");
//        }
//    }
//
//    private static boolean confirm(String action) {
//        return readText(action + "? Type YES to confirm: ").equalsIgnoreCase("YES");
//    }
//
//    private static void heading(String title) {
//        System.out.println("\n==========================================");
//        System.out.println("  " + title);
//        System.out.println("==========================================");
//    }
//
//    private static void printRecords(List<?> records) {
//        if (records.isEmpty()) {
//            System.out.println("No records found.");
//        } else {
//            System.out.println("Records found: " + records.size());
//            for (Object record : records) System.out.println("  " + record);
//        }
//    }
//
//    private static void printProducts(List<Product> products) {
//        if (products.isEmpty()) {
//            System.out.println("No products found.");
//            return;
//        }
//        System.out.println("Products found: " + products.size());
//        System.out.printf("%-5s %-24s %-9s %-9s %10s %8s%n",
//                "ID", "NAME", "CATEGORY", "SUPPLIER", "PRICE", "STOCK");
//        System.out.println("-----------------------------------------------------------------------");
//        for (Product product : products) {
//            System.out.printf("%-5d %-24.24s %-9d %-9d %10.2f %8d%n",
//                    product.getProductId(), product.getProductName(),
//                    product.getCategoryId(), product.getSupplierId(),
//                    product.getPrice(), product.getQuantity());
//        }
//    }
//
//    public static void main(String[] args) {
//        DBConnection.createDatabase();
//        try (Connection con = DBConnection.getConnection()) {
//            if (con == null) {
//                System.out.println("Cannot connect to MySQL. Check that the server is running.");
//                return;
//            }
//        } catch (SQLException e) {
//            System.out.println("Cannot connect to MySQL: " + e.getMessage());
//            return;
//        }
//        DatabaseInitializer.initializeTables();
//
//        int choice;
//
//        heading("INVENTORY MANAGEMENT SYSTEM");
//        System.out.println("Database ready. Choose an option to begin.");
//
//        do {
//
//            showMainMenu();
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    productManagement();
//                    break;
//
//                case 2:
//                    categoryManagement();
//                    break;
//
//                case 3:
//                    supplierManagement();
//                    break;
//
//                case 4:
//                    purchaseManagement();
//                    break;
//
//                case 5:
//                    salesManagement();
//                    break;
//
//                case 6:
//                    stockManagement();
//                    break;
//
//                case 7:
//                    reportsManagement();
//                    break;
//
//                case 0:
//                    System.out.println("\nThanks for using Inventory Management System.");
//                    break;
//
//                default:
//                    System.out.println("\nInvalid choice! Please try again.");
//            }
//
//        } while (choice != 0);
//
//        sc.close();
//    }
//
//
//    // ================= MAIN MENU =================
//
//    public static void showMainMenu() {
//
//        heading("MAIN MENU");
//
//        System.out.println("1. Product Management");
//        System.out.println("2. Category Management");
//        System.out.println("3. Supplier Management");
//        System.out.println("4. Purchase / Stock In");
//        System.out.println("5. Sales / Stock Out");
//        System.out.println("6. Stock Management");
//        System.out.println("7. Reports");
//        System.out.println("0. Exit");
//
//        System.out.println("------------------------------------------");
//    }
//
//
//    // ================= PRODUCT MENU =================
//
//    public static void productManagement() {
//
//        int choice;
//
//        do {
//
//            heading("PRODUCT MANAGEMENT");
//            System.out.println("1. Add Product");
//            System.out.println("2. View All Products");
//            System.out.println("3. Search Product");
//            System.out.println("4. Update Product");
//            System.out.println("5. Delete Product");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    System.out.println(productService.addProduct(
//                            readRequiredText("Product name: "),
//                            readInt("Category ID: "),
//                            readInt("Supplier ID: "),
//                            readDouble("Price: "),
//                            readInt("Initial quantity: "))
//                            ? "Product added." : "Product not added.");
//                    break;
//
//                case 2:
//                    printProducts(productService.getAllProducts());
//                    break;
//
//                case 3:
//                    Product foundProduct = productService.getProductById(readInt("Product ID: "));
//                    System.out.println(foundProduct == null ? "Product not found." : foundProduct);
//                    break;
//
//                case 4:
//                    int productId = readInt("Product ID to update: ");
//                    if (productService.getProductById(productId) == null) {
//                        System.out.println("Product not found.");
//                        break;
//                    }
//                    System.out.println(productService.updateProduct(productId,
//                            readRequiredText("New product name: "),
//                            readInt("New category ID: "),
//                            readInt("New supplier ID: "),
//                            readDouble("New price: "),
//                            readInt("New quantity: "))
//                            ? "Product updated." : "Product not updated.");
//                    break;
//
//                case 5:
//                    int deleteProductId = readInt("Product ID to delete: ");
//                    Product productToDelete = productService.getProductById(deleteProductId);
//                    if (productToDelete == null) {
//                        System.out.println("Product not found.");
//                    } else if (confirm("Delete " + productToDelete.getProductName())) {
//                        System.out.println(productService.deleteProduct(deleteProductId)
//                                ? "Product deleted." : "Product not deleted. It may be used by a purchase or sale.");
//                    } else {
//                        System.out.println("Deletion cancelled.");
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= CATEGORY MENU =================
//
//    public static void categoryManagement() {
//
//        int choice;
//
//        do {
//
//            heading("CATEGORY MANAGEMENT");
//            System.out.println("1. Add Category");
//            System.out.println("2. View Categories");
//            System.out.println("3. Update Category");
//            System.out.println("4. Delete Category");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    System.out.println(categoryService.addCategory(readRequiredText("Category name: "))
//                            ? "Category added." : "Category not added.");
//                    break;
//
//                case 2:
//                    printRecords(categoryService.getAllCategories());
//                    break;
//
//                case 3:
//                    int categoryId = readInt("Category ID to update: ");
//                    if (categoryService.getCategoryById(categoryId) == null) {
//                        System.out.println("Category not found.");
//                        break;
//                    }
//                    System.out.println(categoryService.updateCategory(categoryId,
//                            readRequiredText("New category name: "))
//                            ? "Category updated." : "Category not updated.");
//                    break;
//
//                case 4:
//                    int deleteCategoryId = readInt("Category ID to delete: ");
//                    if (categoryService.getCategoryById(deleteCategoryId) == null) {
//                        System.out.println("Category not found.");
//                    } else if (confirm("Delete category " + deleteCategoryId)) {
//                        System.out.println(categoryService.deleteCategory(deleteCategoryId)
//                                ? "Category deleted." : "Category not deleted. It may be used by products.");
//                    } else {
//                        System.out.println("Deletion cancelled.");
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= SUPPLIER MENU =================
//
//    public static void supplierManagement() {
//
//        int choice;
//
//        do {
//
//            heading("SUPPLIER MANAGEMENT");
//            System.out.println("1. Add Supplier");
//            System.out.println("2. View Suppliers");
//            System.out.println("3. Search Supplier");
//            System.out.println("4. Update Supplier");
//            System.out.println("5. Delete Supplier");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    System.out.println(supplierService.addSupplier(
//                            readRequiredText("Supplier name: "), readText("Phone: "),
//                            readText("Email: "), readText("Address: "))
//                            ? "Supplier added." : "Supplier not added.");
//                    break;
//
//                case 2:
//                    printRecords(supplierService.getAllSuppliers());
//                    break;
//
//                case 3:
//                    Supplier foundSupplier = supplierService.getSupplierById(readInt("Supplier ID: "));
//                    System.out.println(foundSupplier == null ? "Supplier not found." : foundSupplier);
//                    break;
//
//                case 4:
//                    int supplierId = readInt("Supplier ID to update: ");
//                    if (supplierService.getSupplierById(supplierId) == null) {
//                        System.out.println("Supplier not found.");
//                        break;
//                    }
//                    System.out.println(supplierService.updateSupplier(supplierId,
//                            readRequiredText("New supplier name: "), readText("New phone: "),
//                            readText("New email: "), readText("New address: "))
//                            ? "Supplier updated." : "Supplier not updated.");
//                    break;
//
//                case 5:
//                    int deleteSupplierId = readInt("Supplier ID to delete: ");
//                    if (supplierService.getSupplierById(deleteSupplierId) == null) {
//                        System.out.println("Supplier not found.");
//                    } else if (confirm("Delete supplier " + deleteSupplierId)) {
//                        System.out.println(supplierService.deleteSupplier(deleteSupplierId)
//                                ? "Supplier deleted." : "Supplier not deleted. It may be used by products or purchases.");
//                    } else {
//                        System.out.println("Deletion cancelled.");
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= PURCHASE MENU =================
//
//    public static void purchaseManagement() {
//
//        int choice;
//
//        do {
//
//            heading("PURCHASE / STOCK IN");
//            System.out.println("1. Create Purchase");
//            System.out.println("2. View Purchases");
//            System.out.println("3. View Purchase Details");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    purchaseService.createPurchase(
//                            readInt("Supplier ID: "), readInt("Product ID: "),
//                            readInt("Quantity: "), readDouble("Purchase price per unit: "));
//                    break;
//
//                case 2:
//                    List<Purchase> purchases = purchaseService.getAllPurchases();
//                    if (purchases.isEmpty()) System.out.println("No purchases found.");
//                    for (Purchase purchase : purchases) {
//                        System.out.println(purchase.getPurchaseCode() + " | " + purchase);
//                    }
//                    break;
//
//                case 3:
//                    int purchaseId = readInt("Purchase ID: ");
//                    Purchase selectedPurchase = null;
//                    for (Purchase purchase : purchaseService.getAllPurchases()) {
//                        if (purchase.getPurchaseId() == purchaseId) {
//                            selectedPurchase = purchase;
//                            break;
//                        }
//                    }
//                    if (selectedPurchase == null) {
//                        System.out.println("Purchase not found.");
//                    } else {
//                        System.out.println(selectedPurchase.getPurchaseCode() + " | " + selectedPurchase);
//                        printRecords(purchaseService.getPurchaseItems(purchaseId));
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= SALES MENU =================
//
//    public static void salesManagement() {
//
//        int choice;
//
//        do {
//
//            heading("SALES / STOCK OUT");
//            System.out.println("1. Create Sale");
//            System.out.println("2. View Sales");
//            System.out.println("3. View Sale Details");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    saleService.createSale(readRequiredText("Customer name: "),
//                            readInt("Product ID: "), readInt("Quantity: "),
//                            readDouble("Selling price per unit: "));
//                    break;
//
//                case 2:
//                    List<Sale> sales = saleService.getAllSales();
//                    if (sales.isEmpty()) System.out.println("No sales found.");
//                    for (Sale sale : sales) {
//                        System.out.println(sale.getSaleCode() + " | " + sale);
//                    }
//                    break;
//
//                case 3:
//                    int saleId = readInt("Sale ID: ");
//                    Sale selectedSale = null;
//                    for (Sale sale : saleService.getAllSales()) {
//                        if (sale.getSaleId() == saleId) {
//                            selectedSale = sale;
//                            break;
//                        }
//                    }
//                    if (selectedSale == null) {
//                        System.out.println("Sale not found.");
//                    } else {
//                        System.out.println(selectedSale.getSaleCode() + " | " + selectedSale);
//                        printRecords(saleService.getSaleItems(saleId));
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= STOCK MENU =================
//
//    public static void stockManagement() {
//
//        int choice;
//
//        do {
//
//            heading("STOCK MANAGEMENT");
//            System.out.println("1. View Current Stock");
//            System.out.println("2. View Low Stock Products");
//            System.out.println("3. Search Stock By Product");
//            System.out.println("4. Sort Products By Quantity");
//            System.out.println("5. Sort Products By Price");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    printProducts(inventoryService.getAllProducts());
//                    break;
//
//                case 2:
//                    int threshold = readInt("Low-stock threshold: ");
//                    if (threshold < 0) {
//                        System.out.println("Threshold cannot be negative.");
//                    } else {
//                        printProducts(inventoryService.getLowStockProducts(threshold));
//                    }
//                    break;
//
//                case 3:
//                    printProducts(inventoryService.searchByName(readRequiredText("Product name to search: ")));
//                    break;
//
//                case 4:
//                    int quantityOrder = readInt("1. Lowest first  2. Highest first: ");
//                    if (quantityOrder == 1 || quantityOrder == 2) {
//                        printProducts(inventoryService.sortByQuantity(quantityOrder == 1));
//                    } else {
//                        System.out.println("Invalid sort choice.");
//                    }
//                    break;
//
//                case 5:
//                    int priceOrder = readInt("1. Lowest first  2. Highest first: ");
//                    if (priceOrder == 1 || priceOrder == 2) {
//                        printProducts(inventoryService.sortByPrice(priceOrder == 1));
//                    } else {
//                        System.out.println("Invalid sort choice.");
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//
//
//    // ================= REPORT MENU =================
//
//    public static void reportsManagement() {
//
//        int choice;
//
//        do {
//
//            heading("REPORTS");
//            System.out.println("1. Total Products");
//            System.out.println("2. Total Stock Value");
//            System.out.println("3. Purchase Report");
//            System.out.println("4. Sales Report");
//            System.out.println("5. Low Stock Report");
//            System.out.println("0. Back");
//
//            choice = readInt("Select an option: ");
//
//            switch (choice) {
//
//                case 1:
//                    System.out.println("Total products: " + inventoryService.getAllProducts().size());
//                    break;
//
//                case 2:
//                    double stockValue = 0;
//                    for (Product product : inventoryService.getAllProducts()) {
//                        stockValue += product.getPrice() * product.getQuantity();
//                    }
//                    System.out.printf("Total stock value: %.2f%n", stockValue);
//                    break;
//
//                case 3:
//                    List<Purchase> purchaseReport = purchaseService.getAllPurchases();
//                    double purchaseTotal = 0;
//                    for (Purchase purchase : purchaseReport) {
//                        System.out.println(purchase.getPurchaseCode() + " | " + purchase);
//                        purchaseTotal += purchase.getTotalAmount();
//                    }
//                    System.out.printf("Purchases: %d | Total amount: %.2f%n",
//                            purchaseReport.size(), purchaseTotal);
//                    break;
//
//                case 4:
//                    List<Sale> saleReport = saleService.getAllSales();
//                    double saleTotal = 0;
//                    for (Sale sale : saleReport) {
//                        System.out.println(sale.getSaleCode() + " | " + sale);
//                        saleTotal += sale.getTotalAmount();
//                    }
//                    System.out.printf("Sales: %d | Total amount: %.2f%n",
//                            saleReport.size(), saleTotal);
//                    break;
//
//                case 5:
//                    int lowStockThreshold = readInt("Low-stock threshold: ");
//                    if (lowStockThreshold < 0) {
//                        System.out.println("Threshold cannot be negative.");
//                    } else {
//                        printProducts(inventoryService.getLowStockProducts(lowStockThreshold));
//                    }
//                    break;
//
//                case 0:
//                    System.out.println("Returning to Main Menu...");
//                    break;
//
//                default:
//                    System.out.println("Invalid choice!");
//            }
//
//        } while (choice != 0);
//    }
//}

package ims.project.main;

import java.util.Scanner;
import java.util.List;
import java.sql.Connection;
import java.sql.SQLException;
import ims.project.model.Product;
import ims.project.service.InventoryService;
import ims.project.model.Purchase;
import ims.project.model.Sale;
import ims.project.model.Supplier;
import ims.project.service.CategoryService;
import ims.project.service.ProductService;
import ims.project.service.PurchaseService;
import ims.project.service.SaleService;
import ims.project.service.SupplierService;

import ims.project.db.DBConnection;
import ims.project.db.DatabaseInitializer;

public class IMS_Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final ProductService productService = new ProductService();
    private static final CategoryService categoryService = new CategoryService();
    private static final SupplierService supplierService = new SupplierService();
    private static final PurchaseService purchaseService = new PurchaseService();
    private static final SaleService saleService = new SaleService();
    private static final InventoryService inventoryService = new InventoryService();

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(value)) return value;
            } catch (NumberFormatException e) {
                // Invalid input is reported below.
            }
            System.out.println("Please enter a valid number.");
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            String value = readText(prompt);
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static boolean confirm(String action) {
        return readText(action + "? Type YES to confirm: ").equalsIgnoreCase("YES");
    }

    private static void heading(String title) {
        IMS_UI.heading(title);
    }

    private static void printRecords(List<?> records) {
        IMS_UI.records(records);
    }

    private static void printProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println("Products found: " + products.size());
        System.out.printf("%-5s %-24s %-9s %-9s %10s %8s%n",
                "ID", "NAME", "CATEGORY", "SUPPLIER", "PRICE", "STOCK");
        System.out.println("-----------------------------------------------------------------------");
        for (Product product : products) {
            System.out.printf("%-5d %-24.24s %-9d %-9d %10.2f %8d%n",
                    product.getProductId(), product.getProductName(),
                    product.getCategoryId(), product.getSupplierId(),
                    product.getPrice(), product.getQuantity());
        }
    }
}
