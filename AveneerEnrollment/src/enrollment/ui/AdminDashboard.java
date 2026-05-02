package enrollment.ui;

import enrollment.model.Admin;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;

public class AdminDashboard extends javax.swing.JFrame {

    private final Admin admin;

    public AdminDashboard(Admin admin) {
        this.admin = admin;
        initComponents();
        applyTheme();
        setSize(740, 480);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblLogo = new javax.swing.JLabel();
        lblHeaderTitle = new javax.swing.JLabel();
        lblHeaderUser = new javax.swing.JLabel();
        pnlHeader = new javax.swing.JPanel();
        lblSection = new javax.swing.JLabel();
        btnEnrollment = new javax.swing.JButton();
        btnArchive = new javax.swing.JButton();
        btnSubjects = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        txtNote = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aveneer SHS - Admin Dashboard");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setText("LOGO");
        getContentPane().add(lblLogo);
        lblLogo.setBounds(15, 10, 70, 70);

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(70, 30, 50));
        lblHeaderTitle.setText("Admin Dashboard");
        getContentPane().add(lblHeaderTitle);
        lblHeaderTitle.setBounds(100, 10, 400, 32);

        lblHeaderUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblHeaderUser.setForeground(new java.awt.Color(70, 30, 50));
        lblHeaderUser.setText("Logged in:");
        getContentPane().add(lblHeaderUser);
        lblHeaderUser.setBounds(100, 48, 500, 22);

        pnlHeader.setBackground(new java.awt.Color(255, 182, 193));
        getContentPane().add(pnlHeader);
        pnlHeader.setBounds(0, 0, 720, 90);

        lblSection.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSection.setForeground(new java.awt.Color(231, 84, 128));
        lblSection.setText("Manage System");
        getContentPane().add(lblSection);
        lblSection.setBounds(40, 110, 300, 28);

        btnEnrollment.setBackground(new java.awt.Color(255, 182, 193));
        btnEnrollment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEnrollment.setForeground(new java.awt.Color(70, 30, 50));
        btnEnrollment.setText("Manage Enrollment (CRUD)");
        btnEnrollment.setFocusPainted(false);
        btnEnrollment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnrollmentActionPerformed(evt);
            }
        });
        getContentPane().add(btnEnrollment);
        btnEnrollment.setBounds(40, 160, 300, 60);

        btnArchive.setBackground(new java.awt.Color(255, 182, 193));
        btnArchive.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnArchive.setForeground(new java.awt.Color(70, 30, 50));
        btnArchive.setText("Archive / Deleted Records");
        btnArchive.setFocusPainted(false);
        btnArchive.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArchiveActionPerformed(evt);
            }
        });
        getContentPane().add(btnArchive);
        btnArchive.setBounds(40, 240, 300, 60);

        btnSubjects.setBackground(new java.awt.Color(255, 182, 193));
        btnSubjects.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSubjects.setForeground(new java.awt.Color(70, 30, 50));
        btnSubjects.setText("View Subjects");
        btnSubjects.setFocusPainted(false);
        btnSubjects.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubjectsActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubjects);
        btnSubjects.setBounds(360, 160, 300, 60);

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
        btnLogout.setBounds(360, 240, 300, 60);

        txtNote.setBackground(new java.awt.Color(255, 240, 245));
        txtNote.setEditable(false);
        txtNote.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtNote.setLineWrap(true);
        txtNote.setWrapStyleWord(true);
        txtNote.setText("CRUD: Create / Read / Update / Archive(soft delete) student records.\nPermanent delete is allowed only from the Archive section.\nStudents cannot edit records - only Admin can.");
        getContentPane().add(txtNote);
        txtNote.setBounds(40, 330, 620, 100);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEnrollmentActionPerformed(java.awt.event.ActionEvent evt) {
        new EnrollmentManagerFrame().setVisible(true);
    }

    private void btnArchiveActionPerformed(java.awt.event.ActionEvent evt) {
        new ArchiveFrame().setVisible(true);
    }

    private void btnSubjectsActionPerformed(java.awt.event.ActionEvent evt) {
        new SubjectsFrame(null).setVisible(true);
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
        lblHeaderUser.setText("Logged in: " + admin.getFullName());
        txtNote.setBorder(BorderFactory.createLineBorder(Theme.PINK_PRIMARY, 1));
        btnEnrollment.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnArchive.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnSubjects.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnLogout.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnArchive;
    private javax.swing.JButton btnEnrollment;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSubjects;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblHeaderUser;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblSection;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTextArea txtNote;
    // End of variables declaration//GEN-END:variables
}
