package enrollment.dao;

import enrollment.db.DBConnection;
import enrollment.model.Admin;
import enrollment.model.Student;
import enrollment.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Data-access object for the users table. */
public class UserDAO {

    /** Authenticate by username + password. Returns Admin or Student object. */
    public User login(String username, String password) {
        String sql = "SELECT user_id, username, password, role, full_name "
                   + "FROM users WHERE username = ? AND password = ?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString("role");
                    int id = rs.getInt("user_id");
                    String uname = rs.getString("username");
                    String pwd = rs.getString("password");
                    String fname = rs.getString("full_name");
                    if ("ADMIN".equalsIgnoreCase(role)) {
                        return new Admin(id, uname, pwd, fname);
                    } else {
                        return new Student(id, uname, pwd, fname);
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /** Register a new user. Returns the new user_id, or -1 on failure. */
    public int register(String username, String password, String role, String fullName) {
        String sql = "INSERT INTO users(username, password, role, full_name) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            ps.setString(4, fullName);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return -1;
    }

    /** Simple row holder used by the admin "link account" dropdown. */
    public static class UserRow {
        public final int userId;
        public final String username;
        public final String fullName;
        public UserRow(int userId, String username, String fullName) {
            this.userId = userId;
            this.username = username;
            this.fullName = fullName;
        }
        @Override public String toString() {
            return username + "  -  " + fullName;
        }
    }

    /** Returns all users with role STUDENT, for linking to a student record. */
    public List<UserRow> listStudentUsers() {
        List<UserRow> list = new ArrayList<>();
        String sql = "SELECT user_id, username, full_name FROM users "
                   + "WHERE role = 'STUDENT' ORDER BY username";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new UserRow(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("full_name")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public boolean usernameExists(String username) {
        String sql = "SELECT 1 FROM users WHERE username = ?";
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
