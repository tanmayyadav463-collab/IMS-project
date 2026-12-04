package ims.project.model;

public class Product {

    private int productId;
    private String productName;
    private int categoryId;
    private int supplierId;
    private double price;
    private int quantity;

    // Default Constructor
    public Product() {
    }

    // Parameterized Constructor
    public Product(int productId,
                   String productName,
                   int categoryId,
                   int supplierId,
                   double price,
                   int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
        this.price = price;
        this.quantity = quantity;
    }

    // Constructor without ID
    public Product(String productName,
                   int categoryId,
                   int supplierId,
                   double price,
                   int quantity) {

        this.productName = productName;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter and Setter for Product ID
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    // Getter and Setter for Product Name
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    // Getter and Setter for Category ID
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    // Getter and Setter for Supplier ID
    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    // Getter and Setter for Price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getter and Setter for Quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId
                + " | Name: " + productName
                + " | Category ID: " + categoryId
                + " | Supplier ID: " + supplierId
                + " | Price: ₹" + price
                + " | Quantity: " + quantity;
    }
}