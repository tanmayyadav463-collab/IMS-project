package ims.project.model;

public class PurchaseItem {
	private int purchaseItemId;
    private int purchaseId;
    private int productId;
    private int quantity;
    private double price;
	
    
    
    public PurchaseItem() {
		super();
	}


	public PurchaseItem(int purchaseItemId, int purchaseId, int productId, int quantity, double price) {
		super();
		this.purchaseItemId = purchaseItemId;
		this.purchaseId = purchaseId;
		this.productId = productId;
		this.quantity = quantity;
		this.price = price;
	}

	
	
	public PurchaseItem(int purchaseId, int productId, int quantity, double price) {
		super();
		this.purchaseId = purchaseId;
		this.productId = productId;
		this.quantity = quantity;
		this.price = price;
	}


	public int getPurchaseItemId() {
		return purchaseItemId;
	}


	public void setPurchaseItemId(int purchaseItemId) {
		this.purchaseItemId = purchaseItemId;
	}


	public int getPurchaseId() {
		return purchaseId;
	}


	public void setPurchaseId(int purchaseId) {
		this.purchaseId = purchaseId;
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
		return "Purchase Item ID: " + purchaseItemId
                + " | Purchase ID: " + purchaseId
                + " | Product ID: " + productId
                + " | Quantity: " + quantity
                + " | Price: ₹" + price;
	}
    
	
}
