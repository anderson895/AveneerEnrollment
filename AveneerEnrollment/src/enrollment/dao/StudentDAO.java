package enrollment.dao;

import enrollment.db.DBConnection;
import enrollment.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Full CRUD for students table. */
public class StudentDAO {

    public List<Student> findAll(boolean archived) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE is_archived = ? ORDER BY last_name, first_name";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, archived ? 1 : 0);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public Student findByUserId(int userId) {
        String sql = "SELECT * FROM students WHERE user_id = ?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public Student findById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<Student> search(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students "
                   + "WHERE is_archived = 0 AND ("
                   + "lrn LIKE ? OR first_name LIKE ? OR last_name LIKE ? OR strand LIKE ?) "
                   + "ORDER BY last_name";
        String like = "%" + keyword + "%";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            ps.setString(4, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public int insert(Student s) {
        String sql = "INSERT INTO students(user_id, lrn, first_name, last_name, middle_name, "
                   + "gender, birthdate, address, contact, email, grade_level, strand, "
                   + "enrollee_type, school_year) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (s.getUserId() > 0) ps.setInt(1, s.getUserId()); else ps.setNull(1, Types.INTEGER);
            ps.setString(2, s.getLrn());
            ps.setString(3, s.getFirstName());
            ps.setString(4, s.getLastName());
            ps.setString(5, s.getMiddleName());
            ps.setString(6, s.getGender());
            ps.setString(7, s.getBirthdate());
            ps.setString(8, s.getAddress());
            ps.setString(9, s.getContact());
            ps.setString(10, s.getEmail());
            ps.setString(11, s.getGradeLevel());
            ps.setString(12, s.getStrand());
            ps.setString(13, s.getEnrolleeType());
            ps.setString(14, s.getSchoolYear());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    public boolean update(Student s) {
        String sql = "UPDATE students SET user_id=?, lrn=?, first_name=?, last_name=?, middle_name=?, "
                   + "gender=?, birthdate=?, address=?, contact=?, email=?, "
                   + "grade_level=?, strand=?, enrollee_type=?, school_year=? "
                   + "WHERE student_id=?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            if (s.getUserId() > 0) ps.setInt(1, s.getUserId()); else ps.setNull(1, Types.INTEGER);
            ps.setString(2, s.getLrn());
            ps.setString(3, s.getFirstName());
            ps.setString(4, s.getLastName());
            ps.setString(5, s.getMiddleName());
            ps.setString(6, s.getGender());
            ps.setString(7, s.getBirthdate());
            ps.setString(8, s.getAddress());
            ps.setString(9, s.getContact());
            ps.setString(10, s.getEmail());
            ps.setString(11, s.getGradeLevel());
            ps.setString(12, s.getStrand());
            ps.setString(13, s.getEnrolleeType());
            ps.setString(14, s.getSchoolYear());
            ps.setInt(15, s.getStudentId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean archive(int studentId) {
        return setArchived(studentId, true);
    }

    public boolean restore(int studentId) {
        return setArchived(studentId, false);
    }

    private boolean setArchived(int studentId, boolean archived) {
        String sql = "UPDATE students SET is_archived = ? WHERE student_id = ?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, archived ? 1 : 0);
            ps.setInt(2, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    /** Permanent delete - only allowed from Archive section. */
    public boolean deletePermanently(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ? AND is_archived = 1";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    private Student map(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setStudentId(rs.getInt("student_id"));
        s.setUserId(rs.getInt("user_id"));
        s.setLrn(rs.getString("lrn"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setMiddleName(rs.getString("middle_name"));
        s.setGender(rs.getString("gender"));
        Date bd = rs.getDate("birthdate");
        s.setBirthdate(bd == null ? null : bd.toString());
        s.setAddress(rs.getString("address"));
        s.setContact(rs.getString("contact"));
        s.setEmail(rs.getString("email"));
        s.setGradeLevel(rs.getString("grade_level"));
        s.setStrand(rs.getString("strand"));
        s.setEnrolleeType(rs.getString("enrollee_type"));
        s.setSchoolYear(rs.getString("school_year"));
        s.setArchived(rs.getInt("is_archived") == 1);
        s.setFullName((s.getFirstName() + " " + (s.getMiddleName() == null ? "" : s.getMiddleName() + " ")
                       + s.getLastName()).trim().replaceAll("\\s+", " "));
        return s;
    }
}
