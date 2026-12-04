package ims.project.db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeTables() {

        // ============================
        // CATEGORY TABLE
        // ============================

        String categoryTable = """

            CREATE TABLE IF NOT EXISTS categories (

                category_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                category_name VARCHAR(100)
                NOT NULL
                UNIQUE
            )

            """;


        // ============================
        // SUPPLIER TABLE
        // ============================

        String supplierTable = """

            CREATE TABLE IF NOT EXISTS suppliers (

                supplier_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                supplier_name VARCHAR(100)
                NOT NULL,

                phone VARCHAR(15),

                email VARCHAR(100),

                address VARCHAR(255)
            )

            """;


        // ============================
        // PRODUCT TABLE
        // ============================

        String productTable = """

            CREATE TABLE IF NOT EXISTS products (

                product_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                product_name VARCHAR(100)
                NOT NULL,

                category_id INT,

                supplier_id INT,

                price DECIMAL(10,2)
                NOT NULL,

                quantity INT
                DEFAULT 0,

                FOREIGN KEY (category_id)
                REFERENCES categories(category_id),

                FOREIGN KEY (supplier_id)
                REFERENCES suppliers(supplier_id)
            )

            """;


        // ============================
        // PURCHASE TABLE
        // ============================

        String purchaseTable = """

            CREATE TABLE IF NOT EXISTS purchases (

                purchase_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                purchase_code VARCHAR(40)
                NOT NULL
                UNIQUE,

                supplier_id INT
                NOT NULL,

                purchase_date DATETIME
                NOT NULL,

                total_amount DECIMAL(10,2),

                FOREIGN KEY (supplier_id)
                REFERENCES suppliers(supplier_id)
            )

            """;


        // ============================
        // PURCHASE ITEM TABLE
        // ============================

        String purchaseItemTable = """

            CREATE TABLE IF NOT EXISTS purchase_items (

                purchase_item_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                purchase_id INT
                NOT NULL,

                product_id INT
                NOT NULL,

                quantity INT
                NOT NULL,

                price DECIMAL(10,2)
                NOT NULL,

                FOREIGN KEY (purchase_id)
                REFERENCES purchases(purchase_id),

                FOREIGN KEY (product_id)
                REFERENCES products(product_id)
            )

            """;


        // ============================
        // SALES TABLE
        // ============================

        String salesTable = """

            CREATE TABLE IF NOT EXISTS sales (

                sale_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                sale_code VARCHAR(40)
                NOT NULL
                UNIQUE,

                customer_name VARCHAR(100),

                sale_date DATETIME
                NOT NULL,

                total_amount DECIMAL(10,2)
            )

            """;


        // ============================
        // SALE ITEM TABLE
        // ============================

        String saleItemTable = """

            CREATE TABLE IF NOT EXISTS sale_items (

                sale_item_id INT
                PRIMARY KEY
                AUTO_INCREMENT,

                sale_id INT
                NOT NULL,

                product_id INT
                NOT NULL,

                quantity INT
                NOT NULL,

                price DECIMAL(10,2)
                NOT NULL,

                FOREIGN KEY (sale_id)
                REFERENCES sales(sale_id),

                FOREIGN KEY (product_id)
                REFERENCES products(product_id)
            )

            """;


        try (
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement()
        ) {

            // IMPORTANT:
            // Keep this order because of foreign keys.

            stmt.executeUpdate(categoryTable);

            stmt.executeUpdate(supplierTable);

            stmt.executeUpdate(productTable);

            stmt.executeUpdate(purchaseTable);

            stmt.executeUpdate(purchaseItemTable);

            stmt.executeUpdate(salesTable);

            stmt.executeUpdate(saleItemTable);




        } catch (SQLException e) {

            System.out.println(
                    "Error while creating database tables."
            );

            e.printStackTrace();
        }
    }
}
