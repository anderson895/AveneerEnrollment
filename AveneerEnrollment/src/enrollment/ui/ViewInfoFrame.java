package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

public class ViewInfoFrame extends javax.swing.JFrame {

    private final Student loginStudent;

    public ViewInfoFrame(Student loginStudent) {
        this.loginStudent = loginStudent;
        initComponents();
        applyTheme();
        setSize(560, 540);
        setLocationRelativeTo(null);
        loadInfo();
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

        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setText("My Enrollment Information");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 15, 520, 32);

        lblSub.setFont(new java.awt.Font("Segoe UI", java.awt.Font.ITALIC, 12));
        lblSub.setForeground(new java.awt.Color(70, 30, 50));
        lblSub.setText("(Read-only. Contact admin for changes.)");
        getContentPane().add(lblSub);
        lblSub.setBounds(20, 50, 520, 20);

        addRow(lblNameKey,    "Full Name:",     lblName,    85);
        addRow(lblLrnKey,     "LRN:",           lblLrn,     120);
        addRow(lblGenderKey,  "Gender:",        lblGender,  155);
        addRow(lblBirthKey,   "Birthdate:",     lblBirth,   190);
        addRow(lblAddressKey, "Address:",       lblAddress, 225);
        addRow(lblContactKey, "Contact:",       lblContact, 260);
        addRow(lblEmailKey,   "Email:",         lblEmail,   295);
        addRow(lblGradeKey,   "Grade Level:",   lblGrade,   330);
        addRow(lblStrandKey,  "Strand:",        lblStrand,  365);
        addRow(lblTypeKey,    "Enrollee Type:", lblType,    400);
        addRow(lblSYKey,      "School Year:",   lblSY,      435);

        btnClose.setBackground(new java.awt.Color(255, 182, 193));
        btnClose.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btnClose.setForeground(new java.awt.Color(70, 30, 50));
        btnClose.setText("Close");
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        getContentPane().add(btnClose);
        btnClose.setBounds(220, 475, 120, 32);

        setSize(new java.awt.Dimension(560, 540));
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
        dispose();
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
