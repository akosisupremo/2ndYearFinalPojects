package dao;



import models.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO extends BaseDAO {

    public boolean addStudent(Student s) {
        // check duplicate id first
        if (findById(s.getId()) != null) {
            System.out.println("Student ID already exists.");
            return false;
        }

        String sql = "INSERT INTO students (student_id, student_name, year_and_section, student_contact, department) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, s.getId());
            pst.setString(2, s.getName());
            pst.setString(3, s.getYearAndSection());
            pst.setString(4, s.getContact());
            pst.setString(5, s.getDepartment());

            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add student: " + e.getMessage());
            return false;
        }
    }

    public Student findById(int id) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("year_and_section"),
                        rs.getString("student_contact"),
                        rs.getString("department")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error finding student: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("year_and_section"),
                    rs.getString("student_contact"),
                    rs.getString("department")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error getting students: " + e.getMessage());
        }
        return list;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET student_name=?, year_and_section=?, student_contact=?, department=? WHERE student_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, s.getName());
            pst.setString(2, s.getYearAndSection());
            pst.setString(3, s.getContact());
            pst.setString(4, s.getDepartment());
            pst.setInt(5, s.getId());
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }
}
