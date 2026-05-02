package enrollment.ui;

import enrollment.dao.UserDAO;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

public class SignUpFrame extends javax.swing.JFrame {

    public SignUpFrame() {
        initComponents();
        applyTheme();
        setSize(500, 460);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblConfirm = new javax.swing.JLabel();
        txtConfirm = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        btnRegister = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - Sign Up");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblTitle.setFont(lblTitle.getFont().deriveFont(lblTitle.getFont().getStyle() | java.awt.Font.BOLD, lblTitle.getFont().getSize()+12));
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Registration");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 20, 460, 32);

        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("Aveneer SHS Enrollment System");
        getContentPane().add(lblSubtitle);
        lblSubtitle.setBounds(20, 55, 460, 20);

        lblFullName.setText("Full Name:");
        getContentPane().add(lblFullName);
        lblFullName.setBounds(80, 100, 130, 24);
        getContentPane().add(txtFullName);
        txtFullName.setBounds(190, 100, 230, 28);

        lblUsername.setText("Username:");
        getContentPane().add(lblUsername);
        lblUsername.setBounds(80, 140, 130, 24);
        getContentPane().add(txtUsername);
        txtUsername.setBounds(190, 140, 230, 28);

        lblPassword.setText("Password:");
        getContentPane().add(lblPassword);
        lblPassword.setBounds(80, 180, 130, 24);
        getContentPane().add(txtPassword);
        txtPassword.setBounds(190, 180, 230, 28);

        lblConfirm.setText("Confirm Password:");
        getContentPane().add(lblConfirm);
        lblConfirm.setBounds(60, 220, 130, 24);
        getContentPane().add(txtConfirm);
        txtConfirm.setBounds(190, 220, 230, 28);

        lblRole.setText("Sign up as:");
        getContentPane().add(lblRole);
        lblRole.setBounds(80, 260, 130, 24);

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "STUDENT", "ADMIN" }));
        getContentPane().add(cmbRole);
        cmbRole.setBounds(190, 260, 230, 28);

        btnRegister.setBackground(new java.awt.Color(255, 182, 193));
        btnRegister.setFont(btnRegister.getFont().deriveFont(btnRegister.getFont().getStyle() | java.awt.Font.BOLD));
        btnRegister.setText("REGISTER");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegister);
        btnRegister.setBounds(190, 320, 110, 36);

        btnCancel.setBackground(new java.awt.Color(255, 182, 193));
        btnCancel.setFont(btnCancel.getFont().deriveFont(btnCancel.getFont().getStyle() | java.awt.Font.BOLD));
        btnCancel.setText("CANCEL");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancel);
        btnCancel.setBounds(310, 320, 110, 36);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {
        String full = txtFullName.getText().trim();
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String conf = new String(txtConfirm.getPassword());
        String role = (String) cmbRole.getSelectedItem();
        if (role == null || role.isEmpty()) role = "STUDENT";

        if (full.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.",
                    "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!pass.equals(conf)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.",
                    "Mismatch", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (pass.length() < 4) {
            JOptionPane.showMessageDialog(this, "Password must be at least 4 characters.",
                    "Weak Password", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UserDAO dao = new UserDAO();
        if (dao.usernameExists(user)) {
            JOptionPane.showMessageDialog(this, "Username already taken.",
                    "Duplicate", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int newId = dao.register(user, pass, role, full);
        if (newId > 0) {
            JOptionPane.showMessageDialog(this,
                    "Account registered! You may now log in.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            backToLogin();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not register. Check DB connection.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        backToLogin();
    }

    private void backToLogin() {
        dispose();
        new LoginFrame().setVisible(true);
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        btnRegister.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnCancel.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnRegister;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPasswordField txtConfirm;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
