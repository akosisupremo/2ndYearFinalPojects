package dao;

import models.Billing;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillingDAO extends BaseDAO {

    public int addBilling(Billing b) {
        String sql = "INSERT INTO billing (student_id, total_fee,Amount_paid) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, b.getStudentId());
            pst.setDouble(2, b.getTotalFee());
            pst.setDouble(3, b.getAmountPaid());
            pst.executeUpdate();

            try (ResultSet keys = pst.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1); 
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding billing: " + e.getMessage());
        }
        return -1;
    }

    public Billing findById(int student_id) {
        String sql = "SELECT * FROM billing WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, student_id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Billing(
                        rs.getInt("billing_id"),
                        rs.getInt("student_id"),
                        rs.getDouble("total_fee"),
                        rs.getDouble("amount_paid")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error finding billing: " + e.getMessage());
        }
        return null;
    }

    public  List<Billing> viewAll() {
        List<Billing> list = new ArrayList<>();
        String sql = "SELECT * FROM billing ORDER BY billing_id";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Billing b = new Billing(
                    rs.getInt("billing_id"),
                    rs.getInt("student_id"),
                    rs.getDouble("total_fee")
                );
                list.add(b);
            }
        } catch (SQLException e) {
            System.out.println("Error getting billing list: " + e.getMessage());
        }
        return list;
    }

    public boolean updateBilling(Billing b) {
        String sql = "UPDATE billing SET total_fee=?, amount_paid=? WHERE student_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setDouble(1, b.getTotalFee());
            pst.setInt(3, b.getStudentId());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating billing: " + e.getMessage());
            return false;
        }
    }

    
    public boolean deleteBilling(int student_id) {
        String sql = "DELETE FROM billing WHERE student_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, student_id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting billing: " + e.getMessage());
            return false;
        }
    }
}