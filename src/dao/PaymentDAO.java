package dao;

import models.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO extends BaseDAO {

    public int addPayment(Payment p) {
        String sql = "INSERT INTO payments (student_id, billing_id, payment_date, amount, payment_type) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, p.getStudentId());
            pst.setInt(2, p.getBillingId());
            pst.setDate(3, p.getPaymentDate());
            pst.setDouble(4, p.getAmount());
            pst.setString(5, p.getPaymentType());
            pst.executeUpdate();

            try (ResultSet keys = pst.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Error adding payment: " + e.getMessage());
        }
        return -1;
    }

    public List<Payment> getAll() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payments ORDER BY payment_date DESC";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Payment p = new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("student_id"),
                    rs.getInt("billing_id"),
                    rs.getDate("payment_date"),
                    rs.getDouble("amount"),
                    rs.getString("payment_type")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error getting payments: " + e.getMessage());
        }
        return list;
    }

    public boolean deletePayment(int paymentId) {
        String sql = "DELETE FROM payments WHERE payment_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, paymentId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting payment: " + e.getMessage());
            return false;
        }
    }
    
    public Payment findById(int paymentId) {
        String sql = "SELECT * FROM payments WHERE payment_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, paymentId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("student_id"),
                    rs.getInt("billing_id"),
                    rs.getDate("payment_date"),
                    rs.getDouble("amount"),
                    rs.getString("payment_type")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error finding payment: " + e.getMessage());
        }
        return null;
    }


    public List<Payment> findByStudentId(int student_id) {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE student_id=? ORDER BY payment_id DESC";

        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, student_id);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                list.add(new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("student_id"),
                    rs.getInt("billing_id"),
                    rs.getDate("payment_date"),
                    rs.getDouble("amount"),
                    rs.getString("payment_type")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error searching payment: " + e.getMessage());
        }

        return list;
    }

    public boolean updatePayment(Payment p) {
        String sql = "UPDATE payments SET amount=?, payment_type=? WHERE payment_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setDouble(1, p.getAmount());
            pst.setString(2, p.getPaymentType());
            pst.setInt(3, p.getPaymentId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating payment: " + e.getMessage());
            return false;
        }
    }

}