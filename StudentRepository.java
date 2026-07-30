import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    // ===========================
    // Add Student
    // ===========================
    public boolean addStudent(Student student) {
        String sql = """
                INSERT INTO student
                (student_id, student_name, course, semester,
                marks1, marks2, marks3, percentage, grade)
                VALUES (?,?,?,?,?,?,?,?,?)
                """;

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getSemester());

            ps.setInt(5, student.getMarks1());
            ps.setInt(6, student.getMarks2());
            ps.setInt(7, student.getMarks3());

            ps.setDouble(8, student.getPercentage());
            ps.setString(9, student.getGrade());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Unable to add student.");
            System.out.println(e.getMessage());
        }
        return false;
    }

    // ===========================
    // View All Students
    // ===========================
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY student_id";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("course"),
                        rs.getInt("semester"),
                        rs.getInt("marks1"),
                        rs.getInt("marks2"),
                        rs.getInt("marks3")
                );
                students.add(student);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return students;
    }

    // ===========================
    // Search Student
    // ===========================
    public Student searchStudent(int id) {
        String sql = "SELECT * FROM student WHERE student_id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("course"),
                        rs.getInt("semester"),
                        rs.getInt("marks1"),
                        rs.getInt("marks2"),
                        rs.getInt("marks3")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // ===========================
    // Update Student
    // ===========================
    public boolean updateStudent(Student student) {
        String sql = """
                UPDATE student
                SET student_name=?,
                    course=?,
                    semester=?,
                    marks1=?,
                    marks2=?,
                    marks3=?,
                    percentage=?,
                    grade=?
                WHERE student_id=?
                """;

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getSemester());

            ps.setInt(4, student.getMarks1());
            ps.setInt(5, student.getMarks2());
            ps.setInt(6, student.getMarks3());

            ps.setDouble(7, student.getPercentage());
            ps.setString(8, student.getGrade());

            ps.setInt(9, student.getStudentId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    // ===========================
    // Delete Student
    // ===========================
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE student_id=?";

        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    // ===========================
    // Show Percentage & Grade
    // ===========================
    public void showResult(int studentId) {
        Student student = searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println();
        System.out.println("Student    : " + student.getStudentName());
        System.out.printf("Percentage : %.2f%%\n", student.getPercentage());
        System.out.println("Grade      : " + student.getGrade());
    }
}
