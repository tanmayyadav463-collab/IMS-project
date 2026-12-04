package ims.project.dao;

import ims.project.db.DBConnection;
import ims.project.model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CategoryDAO {

    // CREATE
    public boolean addCategory(Category category) {

        String sql = "INSERT INTO categories (category_name) VALUES (?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, category.getCategoryName());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while adding category.");
            e.printStackTrace();

            return false;
        }
    }


    // READ - Get all categories
    public ArrayList<Category> getAllCategories() {

        ArrayList<Category> categoryList = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Category category = new Category();

                category.setCategoryId(
                        rs.getInt("category_id")
                );

                category.setCategoryName(
                        rs.getString("category_name")
                );

                categoryList.add(category);
            }

        } catch (Exception e) {

            System.out.println("Error while fetching categories.");
            e.printStackTrace();
        }

        return categoryList;
    }


    // READ - Get category by ID
    public Category getCategoryById(int categoryId) {

        String sql =
                "SELECT * FROM categories WHERE category_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, categoryId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Category category = new Category();

                category.setCategoryId(
                        rs.getInt("category_id")
                );

                category.setCategoryName(
                        rs.getString("category_name")
                );

                return category;
            }

        } catch (Exception e) {

            System.out.println("Error while fetching category.");
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE
    public boolean updateCategory(Category category) {

        String sql =
                "UPDATE categories SET category_name = ? " +
                "WHERE category_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, category.getCategoryName());
            ps.setInt(2, category.getCategoryId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while updating category.");
            e.printStackTrace();

            return false;
        }
    }


    // DELETE
    public boolean deleteCategory(int categoryId) {

        String sql =
                "DELETE FROM categories WHERE category_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, categoryId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println("Error while deleting category.");
            e.printStackTrace();

            return false;
        }
    }
}