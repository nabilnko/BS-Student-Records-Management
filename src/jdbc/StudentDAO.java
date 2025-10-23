package jdbc;

import java.sql.*;

public class StudentDAO {

    public synchronized void addStudent(String name, int age, String grade) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {

            // ✅ Reset auto-increment if the table is empty
            resetAutoIncrementIfEmpty(conn);

            String sql = "INSERT INTO students(name, age, grade) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, grade);
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        }
    }


    public synchronized void viewStudents() throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("grade"));
            }
        }
    }

    public synchronized void updateStudent(int id, String name, int age, String grade) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE students SET name=?, age=?, grade=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, grade);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("Student updated successfully!");
        }
    }

    public synchronized void deleteStudent(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted successfully!");
        }
    }

    private void resetAutoIncrementIfEmpty(Connection conn) throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM students");
        if (rs.next() && rs.getInt("count") == 0) {
            stmt.executeUpdate("ALTER TABLE students AUTO_INCREMENT = 1");
        }
    }

}

