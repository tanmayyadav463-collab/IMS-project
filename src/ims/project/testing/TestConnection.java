package ims.project.testing;

import java.sql.Connection;
import ims.project.db.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Connection working properly.");
        } else {
            System.out.println("Connection failed.");
        }
    }
}