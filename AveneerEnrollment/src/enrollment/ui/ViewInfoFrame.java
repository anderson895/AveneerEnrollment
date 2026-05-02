package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ViewInfoFrame extends javax.swing.JFrame {

    private final Student loginStudent;

    public ViewInfoFrame(Student loginStudent) {
        this.loginStudent = loginStudent;
        initComponents();
        applyTheme();
        setSize(560, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { backToDashboard(); }
        });
        loadInfo();
    }

    private void backToDashboard() {
        dispose();
        new StudentDashboard(loginStudent).setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        lblNameKey = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblLrnKey = new javax.swing.JLabel();
        lblLrn = new javax.swing.JLabel();
        lblGenderKey = new javax.swing.JLabel();
        lblGender = new javax.swing.JLabel();
        lblBirthKey = new javax.swing.JLabel();
        lblBirth = new javax.swing.JLabel();
        lblAddressKey = new javax.swing.JLabel();
        lblAddress = new javax.swing.JLabel();
        lblContactKey = new javax.swing.JLabel();
        lblContact = new javax.swing.JLabel();
        lblEmailKey = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblGradeKey = new javax.swing.JLabel();
        lblGrade = new javax.swing.JLabel();
        lblStrandKey = new javax.swing.JLabel();
        lblStrand = new javax.swing.JLabel();
        lblTypeKey = new javax.swing.JLabel();
        lblType = new javax.swing.JLabel();
        lblSYKey = new javax.swing.JLabel();
        lblSY = new javax.swing.JLabel();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - My Information (Read Only)");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setText("My Enrollment Information");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 15, 520, 32);

        lblSub.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblSub.setForeground(new java.awt.Color(70, 30, 50));
        lblSub.setText("(Read-only. Contact admin for changes.)");
        getContentPane().add(lblSub);
        lblSub.setBounds(20, 50, 520, 20);

        lblNameKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNameKey.setText("Full Name:");
        getContentPane().add(lblNameKey);
        lblNameKey.setBounds(30, 85, 130, 24);

        lblName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblName.setText("-");
        getContentPane().add(lblName);
        lblName.setBounds(170, 85, 360, 24);

        lblLrnKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLrnKey.setText("LRN:");
        getContentPane().add(lblLrnKey);
        lblLrnKey.setBounds(30, 120, 130, 24);

        lblLrn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLrn.setText("-");
        getContentPane().add(lblLrn);
        lblLrn.setBounds(170, 120, 360, 24);

        lblGenderKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblGenderKey.setText("Gender:");
        getContentPane().add(lblGenderKey);
        lblGenderKey.setBounds(30, 155, 130, 24);

        lblGender.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGender.setText("-");
        getContentPane().add(lblGender);
        lblGender.setBounds(170, 155, 360, 24);

        lblBirthKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBirthKey.setText("Birthdate:");
        getContentPane().add(lblBirthKey);
        lblBirthKey.setBounds(30, 190, 130, 24);

        lblBirth.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBirth.setText("-");
        getContentPane().add(lblBirth);
        lblBirth.setBounds(170, 190, 360, 24);

        lblAddressKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblAddressKey.setText("Address:");
        getContentPane().add(lblAddressKey);
        lblAddressKey.setBounds(30, 225, 130, 24);

        lblAddress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAddress.setText("-");
        getContentPane().add(lblAddress);
        lblAddress.setBounds(170, 225, 360, 24);

        lblContactKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblContactKey.setText("Contact:");
        getContentPane().add(lblContactKey);
        lblContactKey.setBounds(30, 260, 130, 24);

        lblContact.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblContact.setText("-");
        getContentPane().add(lblContact);
        lblContact.setBounds(170, 260, 360, 24);

        lblEmailKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblEmailKey.setText("Email:");
        getContentPane().add(lblEmailKey);
        lblEmailKey.setBounds(30, 295, 130, 24);

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEmail.setText("-");
        getContentPane().add(lblEmail);
        lblEmail.setBounds(170, 295, 360, 24);

        lblGradeKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblGradeKey.setText("Grade Level:");
        getContentPane().add(lblGradeKey);
        lblGradeKey.setBounds(30, 330, 130, 24);

        lblGrade.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblGrade.setText("-");
        getContentPane().add(lblGrade);
        lblGrade.setBounds(170, 330, 360, 24);

        lblStrandKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblStrandKey.setText("Strand:");
        getContentPane().add(lblStrandKey);
        lblStrandKey.setBounds(30, 365, 130, 24);

        lblStrand.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblStrand.setText("-");
        getContentPane().add(lblStrand);
        lblStrand.setBounds(170, 365, 360, 24);

        lblTypeKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTypeKey.setText("Enrollee Type:");
        getContentPane().add(lblTypeKey);
        lblTypeKey.setBounds(30, 400, 130, 24);

        lblType.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblType.setText("-");
        getContentPane().add(lblType);
        lblType.setBounds(170, 400, 360, 24);

        lblSYKey.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSYKey.setText("School Year:");
        getContentPane().add(lblSYKey);
        lblSYKey.setBounds(30, 435, 130, 24);

        lblSY.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSY.setText("-");
        getContentPane().add(lblSY);
        lblSY.setBounds(170, 435, 360, 24);

        btnClose.setBackground(new java.awt.Color(255, 182, 193));
        btnClose.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnClose.setForeground(new java.awt.Color(70, 30, 50));
        btnClose.setText("Back");
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        getContentPane().add(btnClose);
        btnClose.setBounds(120, 480, 140, 32);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addRow(javax.swing.JLabel keyLbl, String text,
                        javax.swing.JLabel valLbl, int y) {
        keyLbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        keyLbl.setText(text);
        getContentPane().add(keyLbl);
        keyLbl.setBounds(30, y, 130, 24);

        valLbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        valLbl.setText("-");
        getContentPane().add(valLbl);
        valLbl.setBounds(170, y, 360, 24);
    }

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {
        backToDashboard();
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        btnClose.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }

    private void loadInfo() {
        StudentDAO dao = new StudentDAO();
        Student s = dao.findByUserId(loginStudent.getUserId());
        if (s == null) {
            JOptionPane.showMessageDialog(this,
                "No enrollment record yet under your account.\n"
              + "Please contact the school admin to add your record.",
                "No Record", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        lblName.setText(s.getFullName());
        lblLrn.setText(safe(s.getLrn()));
        lblGender.setText(safe(s.getGender()));
        lblBirth.setText(safe(s.getBirthdate()));
        lblAddress.setText(safe(s.getAddress()));
        lblContact.setText(safe(s.getContact()));
        lblEmail.setText(safe(s.getEmail()));
        lblGrade.setText(safe(s.getGradeLevel()));
        lblStrand.setText(safe(s.getStrand()));
        lblType.setText(safe(s.getEnrolleeType()));
        lblSY.setText(safe(s.getSchoolYear()));
    }

    private String safe(String v) { return (v == null || v.isEmpty()) ? "-" : v; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblAddressKey;
    private javax.swing.JLabel lblBirth;
    private javax.swing.JLabel lblBirthKey;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblContactKey;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblEmailKey;
    private javax.swing.JLabel lblGender;
    private javax.swing.JLabel lblGenderKey;
    private javax.swing.JLabel lblGrade;
    private javax.swing.JLabel lblGradeKey;
    private javax.swing.JLabel lblLrn;
    private javax.swing.JLabel lblLrnKey;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblNameKey;
    private javax.swing.JLabel lblSY;
    private javax.swing.JLabel lblSYKey;
    private javax.swing.JLabel lblStrand;
    private javax.swing.JLabel lblStrandKey;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblType;
    private javax.swing.JLabel lblTypeKey;
    // End of variables declaration//GEN-END:variables
}
