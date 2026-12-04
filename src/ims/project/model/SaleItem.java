package ims.project.model;

public class SaleItem {

    private int saleItemId;
    private int saleId;
    private int productId;
    private int quantity;
    private double price;

    // Default Constructor
    public SaleItem() {
    }

    // Parameterized Constructor
    public SaleItem(int saleItemId,
                    int saleId,
                    int productId,
                    int quantity,
                    double price) {

        this.saleItemId = saleItemId;
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    // Constructor without ID
    public SaleItem(int saleId,
                    int productId,
                    int quantity,
                    double price) {

        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters

    public int getSaleItemId() {
        return saleItemId;
    }

    public void setSaleItemId(int saleItemId) {
        this.saleItemId = saleItemId;
    }

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {

        return "Sale Item ID: " + saleItemId
                + " | Sale ID: " + saleId
                + " | Product ID: " + productId
                + " | Quantity: " + quantity
                + " | Price: ₹" + price;
    }
}