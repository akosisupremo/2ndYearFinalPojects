package dao;

import database.DatabaseConnection;

import java.sql.*;

public class ReportDAO extends BaseDAO {

    public static void reportStudentList() {
        String sql = "SELECT * FROM students ORDER BY student_id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Name | Year & Section | Contact | Department");
            System.out.println("------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("year_and_section") + " | " +
                        rs.getString("student_contact") + " | " +
                        rs.getString("department"));
            }

        } catch (SQLException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }

    public static void reportBillingSummary() {
        String sql = "SELECT s.student_id, s.student_name, s.year_and_section, s.student_contact, s.department, " +
                     "b.billing_id, b.total_fee, b.amount_paid, (b.total_fee - b.amount_paid) AS balance " +
                     "FROM students s JOIN billing b ON s.student_id = b.student_id " +
                     "ORDER BY balance DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Name | YearSection | Contact | Dept | BillingID | TotalFee | Paid | Balance");
            System.out.println("---------------------------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("year_and_section") + " | " +
                        rs.getString("student_contact") + " | " +
                        rs.getString("department") + " | " +
                        rs.getInt("billing_id") + " | " +
                        rs.getDouble("total_fee") + " | " +
                        rs.getDouble("amount_paid") + " | " +
                        rs.getDouble("balance"));
            }

        } catch (SQLException e) {
            System.out.println("Error generating billing report: " + e.getMessage());
        }
    }

    public static void reportPaymentSummary() {
        // Total paid per student (sum of payments) and latest payment info
        String sql = "SELECT s.student_id, s.student_name, s.year_and_section, s.student_contact, s.department, " +
                     "p.payment_id, p.billing_id, p.payment_date, p.amount, p.payment_type, " +
                     "(SELECT IFNULL(SUM(amount),0) FROM payments p2 WHERE p2.student_id = s.student_id) AS total_paid " +
                     "FROM students s LEFT JOIN payments p ON s.student_id = p.student_id " +
                     "ORDER BY s.student_id, p.payment_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Name | Year & Section | Contact | Department | PaymentID | BillingID | Date | Amount | Type | TotalPaid");
            System.out.println("---------------------------------------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " +
                        rs.getString("student_name") + " | " +
                        rs.getString("year_and_section") + " | " +
                        rs.getString("student_contact") + " | " +
                        rs.getString("department") + " | " +
                        rs.getInt("payment_id") + " | " +
                        rs.getInt("billing_id") + " | " +
                        rs.getDate("payment_date") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getString("payment_type") + " | " +
                        rs.getDouble("total_paid"));
            }

        } catch (SQLException e) {
            System.out.println("Error generating payment report: " + e.getMessage());
        }
    }

    public static void reportOutstandingBalance() {
        String sql = "SELECT s.student_id, s.student_name, s.year_and_section, s.student_contact, s.department, " +
                     "b.billing_id, b.total_fee, IFNULL(SUM(p.amount), 0) AS total_paid, (b.total_fee - IFNULL(SUM(p.amount),0)) AS balance " +
                     "FROM students s JOIN billing b ON s.student_id = b.student_id " +
                     "LEFT JOIN payments p ON b.billing_id = p.billing_id " +
                     "GROUP BY s.student_id, s.student_name, s.year_and_section, s.student_contact, s.department, b.billing_id, b.total_fee " +
                     "HAVING balance > 0";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("ID | Name | Year&Sec | Contact | Dept | TotalFee | Paid | Balance");
            System.out.println("-----------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("student_name") + " | " +
                    rs.getString("year_and_section") + " | " +
                    rs.getString("student_contact") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("total_fee") + " | " +
                    rs.getDouble("total_paid") + " | " +
                    rs.getDouble("balance")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error generating outstanding balance report: " + e.getMessage());
        }
    }
}