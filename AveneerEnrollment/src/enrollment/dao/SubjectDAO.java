package enrollment.dao;

import enrollment.db.DBConnection;
import enrollment.model.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {

    public List<Subject> findBy(String gradeLevel, String strand, String semester) {
        List<Subject> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM subjects WHERE 1=1 ");
        List<String> params = new ArrayList<>();
        if (gradeLevel != null && !gradeLevel.isEmpty()) {
            sql.append("AND grade_level = ? ");
            params.add(gradeLevel);
        }
        if (strand != null && !strand.isEmpty()) {
            sql.append("AND strand = ? ");
            params.add(strand);
        }
        if (semester != null && !semester.isEmpty()) {
            sql.append("AND semester = ? ");
            params.add(semester);
        }
        sql.append("ORDER BY category DESC, subject_name");
        try (Connection c = DBConnection.get();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getString("category"),
                        rs.getString("grade_level"),
                        rs.getString("strand"),
                        rs.getString("semester")
                    ));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
