package enrollment.ui;

import enrollment.model.Student;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;

public class StudentDashboard extends javax.swing.JFrame {

    private final Student student;

    public StudentDashboard(Student student) {
        this.student = student;
        initComponents();
        applyTheme();
        setSize(720, 460);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblHeaderTitle = new javax.swing.JLabel();
        lblHeaderUser = new javax.swing.JLabel();
        lblSection = new javax.swing.JLabel();
        btnView = new javax.swing.JButton();
        btnSubjects = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        txtNote = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aveneer SHS - Student Dashboard");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        pnlHeader.setBackground(new java.awt.Color(255, 182, 193));
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(0, 0, 700, 90);

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setText("LOGO");
        getContentPane().add(lblLogo);
        lblLogo.setBounds(15, 10, 70, 70);

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(70, 30, 50));
        lblHeaderTitle.setText("Student Dashboard");
        getContentPane().add(lblHeaderTitle);
        lblHeaderTitle.setBounds(100, 10, 500, 32);

        lblHeaderUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblHeaderUser.setForeground(new java.awt.Color(70, 30, 50));
        lblHeaderUser.setText("Welcome");
        getContentPane().add(lblHeaderUser);
        lblHeaderUser.setBounds(100, 48, 580, 22);

        lblSection.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSection.setForeground(new java.awt.Color(231, 84, 128));
        lblSection.setText("My Information");
        getContentPane().add(lblSection);
        lblSection.setBounds(40, 110, 300, 28);

        btnView.setBackground(new java.awt.Color(255, 182, 193));
        btnView.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnView.setForeground(new java.awt.Color(70, 30, 50));
        btnView.setText("View My Enrollment Info");
        btnView.setFocusPainted(false);
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });
        getContentPane().add(btnView);
        btnView.setBounds(40, 160, 280, 60);

        btnSubjects.setBackground(new java.awt.Color(255, 182, 193));
        btnSubjects.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSubjects.setForeground(new java.awt.Color(70, 30, 50));
        btnSubjects.setText("View My Subjects");
        btnSubjects.setFocusPainted(false);
        btnSubjects.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubjectsActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubjects);
        btnSubjects.setBounds(360, 160, 280, 60);

        btnLogout.setBackground(new java.awt.Color(255, 153, 170));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(70, 30, 50));
        btnLogout.setText("Logout");
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogout);
        btnLogout.setBounds(40, 240, 600, 50);

        txtNote.setBackground(new java.awt.Color(255, 240, 245));
        txtNote.setEditable(false);
        txtNote.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtNote.setLineWrap(true);
        txtNote.setWrapStyleWord(true);
        txtNote.setText("Note: You can only VIEW your information.\nEditing is restricted to the school admin.\nIf your details are incorrect, please contact the registrar.");
        getContentPane().add(txtNote);
        txtNote.setBounds(40, 310, 600, 90);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        new ViewInfoFrame(student).setVisible(true);
    }

    private void btnSubjectsActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        new SubjectsFrame(student).setVisible(true);
    }

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        new LoginFrame().setVisible(true);
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        ImageIcon icon = Theme.logo(70, 70);
        if (icon != null) {
            lblLogo.setIcon(icon);
            lblLogo.setText("");
        }
        lblHeaderUser.setText(student.welcomeMessage());
        txtNote.setBorder(BorderFactory.createLineBorder(Theme.PINK_PRIMARY, 1));
        btnView.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnSubjects.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnLogout.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSubjects;
    private javax.swing.JButton btnView;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblHeaderUser;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblSection;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTextArea txtNote;
    // End of variables declaration//GEN-END:variables
}
