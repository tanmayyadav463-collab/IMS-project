package ims.project.model;

public class Supplier {

    private int supplierId;
    private String supplierName;
    private String phone;
    private String email;
    private String address;

    // Default Constructor
    public Supplier() {
    }

    // Parameterized Constructor
    public Supplier(int supplierId,
                    String supplierName,
                    String phone,
                    String email,
                    String address) {

        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // Constructor without ID
    public Supplier(String supplierName,
                    String phone,
                    String email,
                    String address) {

        this.supplierName = supplierName;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    // Getter and Setter for Supplier ID
    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    // Getter and Setter for Supplier Name
    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    // Getter and Setter for Phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getter and Setter for Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter and Setter for Address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Supplier ID: " + supplierId
                + " | Name: " + supplierName
                + " | Phone: " + phone
                + " | Email: " + email;
    }
}