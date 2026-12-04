# Inventory Management System (Java)

A console-based inventory management system using Java 17, JDBC, and MySQL. It manages products, categories, suppliers, purchases, sales, stock, and reports. The app creates the `inventory_db` database and its tables on first run.

## Requirements

- Java JDK 17 or newer
- MySQL Server running locally on port 3306
- Maven 3.8 or newer (or Eclipse IDE with Maven support)

## Run from the terminal

1. Clone this repository and enter its folder:

   ```sh
   git clone https://github.com/MayurTank07/Inventory-Management-System-Using-Java.git
   cd Inventory-Management-System-Using-Java
   ```

2. Set your **own local MySQL** credentials. The app uses `root` as the default username and an empty password if these variables are unset. For macOS/Linux:

   ```sh
   export IMS_DB_USER=root
   export IMS_DB_PASSWORD='your-local-mysql-password'
   ```

   For Windows PowerShell:

   ```powershell
   $env:IMS_DB_USER = 'root'
   $env:IMS_DB_PASSWORD = 'your-local-mysql-password'
   ```

   The MySQL user needs permission to create a database and tables. Do not put real passwords in this repository or screenshots.

3. Start MySQL, then run:

   ```sh
   mvn compile exec:java
   ```

   Maven downloads MySQL Connector/J automatically. Use the numbered menu to add sample categories, suppliers, and products, then open a report or stock view for an output screenshot.

## Run in Eclipse

Import the cloned folder with **File → Import → Maven → Existing Maven Projects**. Let Eclipse download Maven dependencies. Set `IMS_DB_USER` and `IMS_DB_PASSWORD` under **Run Configurations → Environment**, then run `ims.project.main.IMS_Main` as a Java application. MySQL must be running first.

## Troubleshooting

- **MySQL JDBC Driver not found:** let Maven finish downloading dependencies, then refresh the Maven project in Eclipse.
- **Database connection failed:** check that MySQL is running on `localhost:3306`, and check the environment variables and database privileges.
"# Inventory-Management-System" 
