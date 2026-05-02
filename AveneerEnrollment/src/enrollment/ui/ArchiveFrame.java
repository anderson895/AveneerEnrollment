package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Admin;
import enrollment.model.Student;

import javax.swing.JOptionPane;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class ArchiveFrame extends javax.swing.JFrame {

    private final StudentDAO dao = new StudentDAO();
    private final Admin admin;
    private DefaultTableModel model;
    // Hand-managed (kept out of the form designer so NetBeans cannot strip it).
    private javax.swing.JTable tblArchive;

    public ArchiveFrame(Admin admin) {
        this.admin = admin;
        initComponents();
        installTable();
        applyTheme();
        btnBack.addActionListener(e -> backToDashboard());
        setSize(920, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { backToDashboard(); }
        });
        load();
    }

    private void backToDashboard() {
        dispose();
        new AdminDashboard(admin).setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        btnRestore = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - Archive (Soft-deleted)");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setText("Archived Student Records");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 10, 800, 32);

        lblSub.setForeground(new java.awt.Color(70, 30, 50));
        lblSub.setText("<html>Records here are <i>soft-deleted</i>. Admin can <b>Restore</b> them back to active enrollment, or <b>Permanently Delete</b> (this is the system's only true delete).</html>");
        getContentPane().add(lblSub);
        lblSub.setBounds(20, 45, 860, 50);
        getContentPane().add(scrollPane);
        scrollPane.setBounds(20, 110, 860, 290);

        btnRestore.setBackground(new java.awt.Color(255, 182, 193));
        btnRestore.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRestore.setForeground(new java.awt.Color(70, 30, 50));
        btnRestore.setText("Restore");
        btnRestore.setFocusPainted(false);
        btnRestore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestoreActionPerformed(evt);
            }
        });
        getContentPane().add(btnRestore);
        btnRestore.setBounds(20, 420, 200, 40);

        btnDelete.setBackground(new java.awt.Color(231, 84, 128));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Permanently Delete");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        getContentPane().add(btnDelete);
        btnDelete.setBounds(240, 420, 220, 40);

        btnRefresh.setBackground(new java.awt.Color(255, 182, 193));
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(70, 30, 50));
        btnRefresh.setText("Refresh");
        btnRefresh.setFocusPainted(false);
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        getContentPane().add(btnRefresh);
        btnRefresh.setBounds(680, 420, 200, 40);

        btnBack.setBackground(new java.awt.Color(255, 182, 193));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(70, 30, 50));
        btnBack.setText("Back");
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        getContentPane().add(btnBack);
        btnBack.setBounds(470, 420, 200, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        backToDashboard();
    }//GEN-LAST:event_btnBackActionPerformed

    private void installTable() {
        tblArchive = new javax.swing.JTable();
        tblArchive.setFont(new java.awt.Font("Segoe UI", 0, 14));
        tblArchive.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "LRN", "Full Name", "Gender", "Grade", "Strand", "Type", "School Year"}) {
            boolean[] canEdit = {false, false, false, false, false, false, false, false};
            @Override public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        tblArchive.setRowHeight(24);
        scrollPane.setViewportView(tblArchive);
    }

    private void btnRestoreActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblArchive.getSelectedRow();
        if (row < 0) { msg("Select a row first."); return; }
        int id = (Integer) model.getValueAt(row, 0);
        if (dao.restore(id)) { msg("Restored back to active list."); load(); }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblArchive.getSelectedRow();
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
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        load();
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        tblArchive.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        tblArchive.getTableHeader().setFont(Theme.BTN);
        model = (DefaultTableModel) tblArchive.getModel();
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnRestore;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration//GEN-END:variables
}
