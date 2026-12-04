package ims.project.service;

import ims.project.dao.CategoryDAO;
import ims.project.model.Category;

import java.util.ArrayList;

public class CategoryService {

    private CategoryDAO categoryDAO;

    public CategoryService() {
        categoryDAO = new CategoryDAO();
    }

    // Add Category
    public boolean addCategory(String categoryName) {

        if (categoryName == null || categoryName.trim().isEmpty()) {
            System.out.println("Category name cannot be empty.");
            return false;
        }

        Category category = new Category(categoryName.trim());

        return categoryDAO.addCategory(category);
    }


    // Get All Categories
    public ArrayList<Category> getAllCategories() {
        return categoryDAO.getAllCategories();
    }


    // Get Category By ID
    public Category getCategoryById(int categoryId) {

        if (categoryId <= 0) {
            System.out.println("Invalid category ID.");
            return null;
        }

        return categoryDAO.getCategoryById(categoryId);
    }


    // Update Category
    public boolean updateCategory(int categoryId,
                                  String categoryName) {

        if (categoryId <= 0) {
            System.out.println("Invalid category ID.");
            return false;
        }

        if (categoryName == null || categoryName.trim().isEmpty()) {
            System.out.println("Category name cannot be empty.");
            return false;
        }

        Category existing =
                categoryDAO.getCategoryById(categoryId);

        if (existing == null) {
            System.out.println("Category not found.");
            return false;
        }

        existing.setCategoryName(categoryName.trim());

        return categoryDAO.updateCategory(existing);
    }


    // Delete Category
    public boolean deleteCategory(int categoryId) {

        if (categoryId <= 0) {
            System.out.println("Invalid category ID.");
            return false;
        }

        Category category =
                categoryDAO.getCategoryById(categoryId);

        if (category == null) {
            System.out.println("Category not found.");
            return false;
        }

        return categoryDAO.deleteCategory(categoryId);
    }
    
    
}