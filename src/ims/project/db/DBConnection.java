package ims.project.db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

	  private static final String URL =
	            "jdbc:mysql://localhost:3306/inventory_db";
	  private static final String SERVER_URL =
	            "jdbc:mysql://localhost:3306/";

	    private static final String USER =
	            System.getenv().getOrDefault("IMS_DB_USER", "root");

	    private static final String PASSWORD =
	            System.getenv().getOrDefault("IMS_DB_PASSWORD", "");
	    

	    
	    
	    public static Connection getConnection()
	    {
	    	Connection conn = null;
	    	
	    	try 
	    	{
	    		 Class.forName("com.mysql.cj.jdbc.Driver");

	             conn = DriverManager.getConnection(
	                     URL,
	                     USER,
	                     PASSWORD
	             );
	             
			} 
	    	catch (ClassNotFoundException e) {

	            System.out.println("MySQL JDBC Driver not found.");
	            e.printStackTrace();

	        } catch (SQLException e) {

	            System.out.println("Database connection failed.");
	            e.printStackTrace();
	        }
	    	
	    	return conn;
	    }
	    
	    
	    
	 // Create database if it does not exist
	    public static void createDatabase() {

	        String sql =
	                "CREATE DATABASE IF NOT EXISTS inventory_db";

	        try (
	            Connection con = DriverManager.getConnection(
	                    SERVER_URL,
	                    USER,
	                    PASSWORD
	            );

	            Statement stmt = con.createStatement()
	        ) {

	            stmt.executeUpdate(sql);


	        } catch (SQLException e) {

	            System.out.println(
	                    "Error while creating database."
	            );

	            e.printStackTrace();
	        }
	    }
	    
	    
}
