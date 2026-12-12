package com.MedicineProject;

import java.sql.*;

public class ExpiryAlert {

    
    public static void showHomeAlerts(Connection con, int userId)
            throws SQLException {

        String query =
            "SELECT medicine_name, expiry_date, " +
            "CASE " +
            "WHEN expiry_date < CURDATE() THEN 'Expired' " +
            "WHEN expiry_date = CURDATE() THEN 'Expires Today' " +
            "ELSE 'Near Expiry' END AS expiry_status " +
            "FROM Home_medicine " +
            "WHERE user_id = ? " +
            "AND expiry_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY) " +
            "ORDER BY expiry_date";

        try (PreparedStatement st = con.prepareStatement(query)) {

            st.setInt(1, userId);

            try (ResultSet rs = st.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== MEDICINE EXPIRY ALERTS =====");

                while (rs.next()) {
                    found = true;

                    String name = rs.getString("medicine_name");
                    String status = rs.getString("expiry_status");

                    System.out.println("Medicine: " + name);

                    if (status.equals("Expired")) {
                        System.out.println("ALERT: Medicine has expired!");
                    } else if (status.equals("Expires Today")) {
                        System.out.println("ALERT: Medicine expires today!");
                    } else {
                        System.out.println("WARNING: Medicine expires within 30 days!");
                    }
                }

                if (!found) {
                    System.out.println("No expiry alerts. All medicines are valid.");
                }
            }
        }
    }

    
    public static void showOrganizationAlerts(Connection con, int userId)
            throws SQLException {

        String query =
            "SELECT md.medicine_name, mb.expiry_date, " +
            "CASE " +
            "WHEN mb.expiry_date < CURDATE() THEN 'Expired' " +
            "WHEN mb.expiry_date = CURDATE() THEN 'Expires Today' " +
            "ELSE 'Near Expiry' END AS expiry_status " +
            "FROM medicine_details md " +
            "JOIN medicine_batch mb ON md.medicine_id = mb.medicine_id " +
            "WHERE md.user_id = ? " +
            "AND mb.expiry_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY) " +
            "ORDER BY mb.expiry_date";

        try (PreparedStatement st = con.prepareStatement(query)) {

            st.setInt(1, userId);

            try (ResultSet rs = st.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== MEDICINE EXPIRY ALERTS =====");

                while (rs.next()) {
                    found = true;

                    String name = rs.getString("medicine_name");
                    String status = rs.getString("expiry_status");

                    System.out.println("Medicine: " + name);

                    if (status.equals("Expired")) {
                        System.out.println("ALERT: Medicine has expired!");
                    } else if (status.equals("Expires Today")) {
                        System.out.println("ALERT: Medicine expires today!");
                    } else {
                        System.out.println("WARNING: Medicine expires within 30 days!");
                    }
                }

                if (!found) {
                    System.out.println("No expiry alerts. All medicines are valid.");
                }
            }
        }
    }
}



