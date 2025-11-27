package StudentManagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students (name, age, course, city) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getCity());

            int affected = ps.executeUpdate();
            if (affected == 1) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) s.setStudentId(rs.getInt(1));
                }
                return true;
            }
        } catch (Exception e) {
            System.err.println("Add student error: " + e.getMessage());
        }
        return false;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET name = ?, age = ?, course = ?, city = ? WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getCity());
            ps.setInt(5, s.getStudentId());

            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            System.err.println("Update student error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            System.err.println("Delete student error: " + e.getMessage());
            return false;
        }
    }

    public Student getStudentById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                }
            }
        } catch (Exception e) {
            System.err.println("Get student error: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM students ORDER BY student_id";
        List<Student> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToStudent(rs));
            }
        } catch (Exception e) {
            System.err.println("Get all students error: " + e.getMessage());
        }
        return list;
    }

    public List<Student> searchByName(String namePattern) {
        String sql = "SELECT * FROM students WHERE name LIKE ? ORDER BY student_id";
        List<Student> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + namePattern + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRowToStudent(rs));
            }
        } catch (Exception e) {
            System.err.println("Search error: " + e.getMessage());
        }
        return list;
    }

    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStudentId(rs.getInt("student_id"));
        s.setName(rs.getString("name"));
        s.setAge(rs.getInt("age"));
        s.setCourse(rs.getString("course"));
        s.setCity(rs.getString("city"));
        return s;
    }
}
