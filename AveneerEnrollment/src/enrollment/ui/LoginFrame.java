package enrollment.ui;

import enrollment.dao.UserDAO;
import enrollment.model.Admin;
import enrollment.model.Student;
import enrollment.model.User;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        applyTheme();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblLogo = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        btnLogin = new javax.swing.JButton();
        btnSignup = new javax.swing.JButton();
        lblFooter = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aveneer SHS - Login");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setText("AVENEER");
        getContentPane().add(lblLogo);
        lblLogo.setBounds(205, 20, 110, 110);

        lblTitle.setFont(lblTitle.getFont().deriveFont(lblTitle.getFont().getStyle() | java.awt.Font.BOLD, lblTitle.getFont().getSize()+12));
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Aveneer Senior High School");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 140, 480, 32);

        lblSubtitle.setFont(lblSubtitle.getFont().deriveFont(lblSubtitle.getFont().getStyle() | java.awt.Font.BOLD, lblSubtitle.getFont().getSize()+4));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("Enrollment System - Login");
        getContentPane().add(lblSubtitle);
        lblSubtitle.setBounds(20, 175, 480, 26);

        lblUsername.setText("Username:");
        getContentPane().add(lblUsername);
        lblUsername.setBounds(90, 230, 100, 24);
        getContentPane().add(txtUsername);
        txtUsername.setBounds(180, 230, 240, 28);

        lblPassword.setText("Password:");
        getContentPane().add(lblPassword);
        lblPassword.setBounds(90, 275, 100, 24);
        getContentPane().add(txtPassword);
        txtPassword.setBounds(180, 275, 240, 28);

        lblRole.setText("Login as:");
        getContentPane().add(lblRole);
        lblRole.setBounds(90, 320, 100, 24);

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADMIN", "STUDENT" }));
        getContentPane().add(cmbRole);
        cmbRole.setBounds(180, 320, 240, 28);

        btnLogin.setBackground(new java.awt.Color(255, 182, 193));
        btnLogin.setFont(btnLogin.getFont().deriveFont(btnLogin.getFont().getStyle() | java.awt.Font.BOLD));
        btnLogin.setText("LOGIN");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogin);
        btnLogin.setBounds(180, 380, 110, 38);

        btnSignup.setBackground(new java.awt.Color(255, 182, 193));
        btnSignup.setFont(btnSignup.getFont().deriveFont(btnSignup.getFont().getStyle() | java.awt.Font.BOLD));
        btnSignup.setText("SIGN UP");
        btnSignup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignupActionPerformed(evt);
            }
        });
        getContentPane().add(btnSignup);
        btnSignup.setBounds(310, 380, 110, 38);

        lblFooter.setFont(lblFooter.getFont().deriveFont((lblFooter.getFont().getStyle() | java.awt.Font.ITALIC) & ~java.awt.Font.BOLD, lblFooter.getFont().getSize()-2));
        lblFooter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFooter.setText("(c) 2026 Aveneer SHS");
        getContentPane().add(lblFooter);
        lblFooter.setBounds(20, 460, 480, 18);

        setSize(new java.awt.Dimension(520, 540));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String role = (String) cmbRole.getSelectedItem();
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in username and password.",
                    "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UserDAO dao = new UserDAO();
        User u = dao.login(user, pass);
        if (u == null) {
            JOptionPane.showMessageDialog(this, "Invalid username or password.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!u.getRole().equalsIgnoreCase(role)) {
            JOptionPane.showMessageDialog(this,
                    "This account is registered as " + u.getRole() +
                    ", not " + role + ".",
                    "Wrong Role", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, u.welcomeMessage(),
                "Login Successful", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        if (u instanceof Admin) {
            new AdminDashboard((Admin) u).setVisible(true);
        } else if (u instanceof Student) {
            new StudentDashboard((Student) u).setVisible(true);
        }
    }

    private void btnSignupActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
        new SignUpFrame().setVisible(true);
    }

    /** Apply theme touches not handled by the form (logo image + bg color). */
    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        ImageIcon icon = Theme.logo(110, 110);
        if (icon != null) {
            lblLogo.setIcon(icon);
            lblLogo.setText("");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnSignup;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
