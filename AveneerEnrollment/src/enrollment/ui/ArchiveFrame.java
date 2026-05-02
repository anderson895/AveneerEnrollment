package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ArchiveFrame extends javax.swing.JFrame {

    private final StudentDAO dao = new StudentDAO();
    private DefaultTableModel model;
    private JTable table;

    public ArchiveFrame() {
        initComponents();
        setLocationRelativeTo(null);
        load();
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Archive (Soft-deleted)");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(900, 520);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JLabel title = new JLabel("Archived Student Records");
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 10, 800, 32);
        add(title);

        JLabel sub = new JLabel(
            "<html>Records here are <i>soft-deleted</i>. "
          + "Admin can <b>Restore</b> them back to active enrollment, "
          + "or <b>Permanently Delete</b> (this is the system's only true delete).</html>");
        sub.setForeground(Theme.TEXT_DARK);
        sub.setBounds(20, 45, 860, 50);
        add(sub);

        model = new DefaultTableModel(new Object[]{
                "ID","LRN","Full Name","Gender","Grade","Strand","Type","SY"
        }, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(22);
        table.setFont(Theme.BODY);
        table.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        table.getTableHeader().setFont(Theme.BTN);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 110, 860, 290);
        add(sp);

        JButton btnRestore = new JButton("Restore");
        styleBtn(btnRestore);
        btnRestore.setBounds(20, 420, 200, 40);
        add(btnRestore);

        JButton btnDelete = new JButton("Permanently Delete");
        styleBtn(btnDelete);
        btnDelete.setBackground(new Color(231, 84, 128));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setBounds(240, 420, 220, 40);
        add(btnDelete);

        JButton btnRefresh = new JButton("Refresh");
        styleBtn(btnRefresh);
        btnRefresh.setBounds(680, 420, 200, 40);
        add(btnRefresh);

        btnRestore.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { msg("Select a row first."); return; }
            int id = (Integer) model.getValueAt(row, 0);
            if (dao.restore(id)) { msg("Restored back to active list."); load(); }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { msg("Select a row first."); return; }
            int id = (Integer) model.getValueAt(row, 0);
            int c = JOptionPane.showConfirmDialog(this,
                "Permanently DELETE this archived record?\nThis cannot be undone.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (c == JOptionPane.YES_OPTION && dao.deletePermanently(id)) {
                msg("Record deleted permanently.");
                load();
            }
        });

        btnRefresh.addActionListener(e -> load());
    }

    private void load() {
        model.setRowCount(0);
        List<Student> list = dao.findAll(true);
        for (Student s : list) {
            model.addRow(new Object[]{
                s.getStudentId(), s.getLrn(), s.getFullName(),
                s.getGender(), s.getGradeLevel(), s.getStrand(),
                s.getEnrolleeType(), s.getSchoolYear()
            });
        }
    }

    private void msg(String t) {
        JOptionPane.showMessageDialog(this, t);
    }

    private void styleBtn(JButton b) {
        b.setBackground(Theme.PINK_PRIMARY);
        b.setForeground(Theme.TEXT_DARK);
        b.setFont(Theme.BTN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }
}
