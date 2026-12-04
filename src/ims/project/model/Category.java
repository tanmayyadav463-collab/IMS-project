package ims.project.model;

public class Category {

    private int categoryId;
    private String categoryName;

    // Default Constructor
    public Category() {
    }

    // Parameterized Constructor
    public Category(int categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    // Constructor without ID
    public Category(String categoryName) {
        this.categoryName = categoryName;
    }

    // Getter
    public int getCategoryId() {
        return categoryId;
    }

    // Setter
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    // Getter
    public String getCategoryName() {
        return categoryName;
    }

    // Setter
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public String toString() {
        return categoryId + " - " + categoryName;
    }
}