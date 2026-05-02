package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.dao.SubjectDAO;
import enrollment.model.Admin;
import enrollment.model.Student;
import enrollment.model.Subject;
import enrollment.model.User;

import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class SubjectsFrame extends javax.swing.JFrame {

    private final SubjectDAO dao = new SubjectDAO();
    private DefaultTableModel model;

    private final User parent;
    private final Student lockedStudent;

    public SubjectsFrame(User parent) {
        this.parent = parent;
        this.lockedStudent = (parent instanceof Student) ? (Student) parent : null;
        initComponents();
        applyTheme();
        setSize(820, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { backToDashboard(); }
        });
        if (lockedStudent != null) loadForLockedStudent();
        else load();
    }

    private void backToDashboard() {
        dispose();
        if (parent instanceof Admin) {
            new AdminDashboard((Admin) parent).setVisible(true);
        } else if (parent instanceof Student) {
            new StudentDashboard((Student) parent).setVisible(true);
        } else {
            new LoginFrame().setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblGradeKey = new javax.swing.JLabel();
        cmbGrade = new javax.swing.JComboBox<>();
        lblStrandKey = new javax.swing.JLabel();
        cmbStrand = new javax.swing.JComboBox<>();
        lblSemKey = new javax.swing.JLabel();
        cmbSem = new javax.swing.JComboBox<>();
        btnFilter = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblSubjects = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - Subjects");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setText("Subjects per Strand / Grade / Semester");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 10, 800, 32);

        lblGradeKey.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        lblGradeKey.setText("Grade:");
        getContentPane().add(lblGradeKey);
        lblGradeKey.setBounds(20, 60, 60, 24);

        cmbGrade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "11", "12" }));
        getContentPane().add(cmbGrade);
        cmbGrade.setBounds(80, 60, 100, 26);

        lblStrandKey.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        lblStrandKey.setText("Strand:");
        getContentPane().add(lblStrandKey);
        lblStrandKey.setBounds(200, 60, 60, 24);

        cmbStrand.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "STEM", "ABM", "HUMSS", "ICT" }));
        getContentPane().add(cmbStrand);
        cmbStrand.setBounds(260, 60, 130, 26);

        lblSemKey.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        lblSemKey.setText("Semester:");
        getContentPane().add(lblSemKey);
        lblSemKey.setBounds(410, 60, 80, 24);

        cmbSem.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "1", "2" }));
        getContentPane().add(cmbSem);
        cmbSem.setBounds(490, 60, 100, 26);

        btnFilter.setBackground(new java.awt.Color(255, 182, 193));
        btnFilter.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnFilter.setForeground(new java.awt.Color(70, 30, 50));
        btnFilter.setText("Filter");
        btnFilter.setFocusPainted(false);
        btnFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterActionPerformed(evt);
            }
        });
        getContentPane().add(btnFilter);
        btnFilter.setBounds(610, 58, 90, 30);

        btnReset.setBackground(new java.awt.Color(255, 182, 193));
        btnReset.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnReset.setForeground(new java.awt.Color(70, 30, 50));
        btnReset.setText("Reset");
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        getContentPane().add(btnReset);
        btnReset.setBounds(710, 58, 90, 30);

        tblSubjects.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        tblSubjects.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Subject Name", "Category", "Grade", "Strand", "Sem"
            }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        tblSubjects.setRowHeight(24);
        scrollPane.setViewportView(tblSubjects);

        getContentPane().add(scrollPane);
        scrollPane.setBounds(20, 100, 780, 360);

        btnBack.setBackground(new java.awt.Color(255, 182, 193));
        btnBack.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnBack.setForeground(new java.awt.Color(70, 30, 50));
        btnBack.setText("← Back");
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backToDashboard();
            }
        });
        getContentPane().add(btnBack);
        btnBack.setBounds(20, 475, 160, 36);

        setSize(new java.awt.Dimension(820, 560));
    }// </editor-fold>//GEN-END:initComponents

    private void btnFilterActionPerformed(java.awt.event.ActionEvent evt) {
        load();
    }

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {
        if (lockedStudent == null) {
            cmbGrade.setSelectedIndex(0);
            cmbStrand.setSelectedIndex(0);
        }
        cmbSem.setSelectedIndex(0);
        load();
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        tblSubjects.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        tblSubjects.getTableHeader().setFont(Theme.BTN);
        tblSubjects.getColumnModel().getColumn(0).setMaxWidth(50);
        tblSubjects.getColumnModel().getColumn(1).setPreferredWidth(330);
        model = (DefaultTableModel) tblSubjects.getModel();
        if (lockedStudent != null) {
            cmbGrade.setSelectedItem(lockedStudent.getGradeLevel());
            cmbStrand.setSelectedItem(lockedStudent.getStrand());
            cmbGrade.setEnabled(false);
            cmbStrand.setEnabled(false);
        }
    }

    private void loadForLockedStudent() {
        StudentDAO sd = new StudentDAO();
        Student fresh = sd.findByUserId(lockedStudent.getUserId());
        if (fresh != null) {
            cmbGrade.setSelectedItem(fresh.getGradeLevel());
            cmbStrand.setSelectedItem(fresh.getStrand());
        }
        load();
    }

    private void load() {
        String g = (String) cmbGrade.getSelectedItem();
        String s = (String) cmbStrand.getSelectedItem();
        String sm = (String) cmbSem.getSelectedItem();
        if ("All".equals(g)) g = null;
        if ("All".equals(s)) s = null;
        if ("All".equals(sm)) sm = null;
        model.setRowCount(0);
        List<Subject> list = dao.findBy(g, s, sm);
        for (Subject sub : list) {
            model.addRow(new Object[]{
                sub.getSubjectId(),
                sub.getSubjectName(),
                sub.getCategory(),
                sub.getGradeLevel(),
                sub.getStrand(),
                sub.getSemester()
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnFilter;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cmbGrade;
    private javax.swing.JComboBox<String> cmbSem;
    private javax.swing.JComboBox<String> cmbStrand;
    private javax.swing.JLabel lblGradeKey;
    private javax.swing.JLabel lblSemKey;
    private javax.swing.JLabel lblStrandKey;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblSubjects;
    // End of variables declaration//GEN-END:variables
}
