package ims.project.util;

import ims.project.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IDGenerator {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static synchronized String generateSaleCode() {

        try (Connection con = DBConnection.getConnection()) {
            return generateSaleCode(con);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Sale code could not be generated.",
                    e
            );
        }
    }

    public static synchronized String generateSaleCode(
            Connection con) throws SQLException {

        String timestamp =
                LocalDateTime.now().format(formatter);

        return String.format(
                "IMS-%s-%04d",
                timestamp,
                getNextSequence(
                        con,
                        "sales",
                        "sale_code",
                        "sale_id"
                )
        );
    }

    public static synchronized String generatePurchaseCode() {

        try (Connection con = DBConnection.getConnection()) {
            return generatePurchaseCode(con);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Purchase code could not be generated.",
                    e
            );
        }
    }

    public static synchronized String generatePurchaseCode(
            Connection con) throws SQLException {

        String timestamp =
                LocalDateTime.now().format(formatter);

        return String.format(
                "IMS-P-%s-%04d",
                timestamp,
                getNextSequence(
                        con,
                        "purchases",
                        "purchase_code",
                        "purchase_id"
                )
        );
    }

    private static int getNextSequence(Connection con,
                                       String tableName,
                                       String codeColumn,
                                       String idColumn)
            throws SQLException {

    	
    	String lockName = "ims_" + tableName + "_code";

    	try (PreparedStatement lock = con.prepareStatement(
    	        "SELECT GET_LOCK(?, 10)")) {
    	    lock.setString(1, lockName);

    	    try (ResultSet result = lock.executeQuery()) {
    	        if (!result.next() || result.getInt(1) != 1) {
    	            throw new SQLException("Could not acquire " + lockName);
    	        }
    	    }
    	}
    	
        String sql =
                "SELECT " + codeColumn + " FROM " + tableName +
                " WHERE " + codeColumn + " IS NOT NULL " +
                "ORDER BY " + idColumn + " DESC LIMIT 1";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return extractSequence(rs.getString(codeColumn)) + 1;
            }
        }

        return 1;
    }

    private static int extractSequence(String code) {

        if (code == null || !code.contains("-")) {
            return 0;
        }

        String sequence =
                code.substring(code.lastIndexOf("-") + 1);

        try {
            return Integer.parseInt(sequence);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
