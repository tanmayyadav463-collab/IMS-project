package ims.project.model;

import java.time.LocalDate;

public class Purchase {
	
	  	private int purchaseId;
	    private int supplierId;
	    private LocalDate purchaseDate;
	    private double totalAmount;
	    private String purchaseCode;
		
	    public String getPurchaseCode() {
	        return purchaseCode;
	    }

	    public void setPurchaseCode(String purchaseCode) {
	        this.purchaseCode = purchaseCode;
	    }
	    
	    public Purchase() {
			super();
		}



		public Purchase(int purchaseId, int supplierId, LocalDate purchaseDate, double totalAmount,
				String purchaseCode) {
			super();
			this.purchaseId = purchaseId;
			this.supplierId = supplierId;
			this.purchaseDate = purchaseDate;
			this.totalAmount = totalAmount;
			this.purchaseCode = purchaseCode;
		}

		public Purchase(int supplierId, LocalDate purchaseDate, double totalAmount) {
			super();
			this.supplierId = supplierId;
			this.purchaseDate = purchaseDate;
			this.totalAmount = totalAmount;
		}


		public int getPurchaseId() {
			return purchaseId;
		}


		public void setPurchaseId(int purchaseId) {
			this.purchaseId = purchaseId;
		}


		public int getSupplierId() {
			return supplierId;
		}


		public void setSupplierId(int supplierId) {
			this.supplierId = supplierId;
		}


		public LocalDate getPurchaseDate() {
			return purchaseDate;
		}


		public void setPurchaseDate(LocalDate purchaseDate) {
			this.purchaseDate = purchaseDate;
		}


		public double getTotalAmount() {
			return totalAmount;
		}


		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}
		
		
		public String toString()
		{
			return "Purchase ID: " + purchaseId
	                + " | Supplier ID: " + supplierId
	                + " | Date: " + purchaseDate
	                + " | Total Amount: ₹" + totalAmount;
		}    
	
}
