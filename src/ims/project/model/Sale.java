package ims.project.model;

import java.time.LocalDate;

public class Sale {

    private int saleId;
    private String customerName;
    private LocalDate saleDate;
    private double totalAmount;
    private String saleCode;
    
    public String getSaleCode() {
        return saleCode;
    }

    public void setSaleCode(String saleCode) {
        this.saleCode = saleCode;
    }

    // Default Constructor
    public Sale() {
    }

    // Parameterized Constructor
    public Sale(int saleId, String customerName, LocalDate saleDate, double totalAmount, String saleCode) {
		super();
		this.saleId = saleId;
		this.customerName = customerName;
		this.saleDate = saleDate;
		this.totalAmount = totalAmount;
		this.saleCode = saleCode;
	}
    

    // Constructor without ID
    public Sale(String customerName,
                LocalDate saleDate,
                double totalAmount) {

        this.customerName = customerName;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
    }

    

	// Getters and Setters

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {

        return "Sale ID: " + saleId
                + " | Customer: " + customerName
                + " | Date: " + saleDate
                + " | Total Amount: ₹" + totalAmount;
    }
}