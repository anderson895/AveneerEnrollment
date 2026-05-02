package enrollment.ui;

import enrollment.dao.UserDAO;

import javax.swing.*;

public class SignUpFrame extends javax.swing.JFrame {

    public SignUpFrame() {
        initComponents();
        buildUI();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - Sign Up");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 460, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

    private void buildUI() {
        setSize(500, 460);
        getContentPane().setLayout(null);
        getContentPane().setBackground(Theme.BG_LIGHT);

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 20, 460, 32);
        getContentPane().add(title);

        JLabel sub = new JLabel("Aveneer SHS Enrollment System", SwingConstants.CENTER);
        sub.setFont(Theme.BODY);
        sub.setForeground(Theme.TEXT_DARK);
        sub.setBounds(20, 55, 460, 20);
        getContentPane().add(sub);

        addLabel("Full Name:", 80, 100);
        JTextField txtFullName = new JTextField();
        txtFullName.setBounds(190, 100, 230, 28);
        getContentPane().add(txtFullName);

        addLabel("Username:", 80, 140);
        JTextField txtUsername = new JTextField();
        txtUsername.setBounds(190, 140, 230, 28);
        getContentPane().add(txtUsername);

        addLabel("Password:", 80, 180);
        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(190, 180, 230, 28);
        getContentPane().add(txtPassword);

        addLabel("Confirm Password:", 60, 220);
        JPasswordField txtConfirm = new JPasswordField();
        txtConfirm.setBounds(190, 220, 230, 28);
        getContentPane().add(txtConfirm);

        addLabel("Sign up as:", 80, 260);
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"STUDENT", "ADMIN"});
        cmbRole.setBounds(190, 260, 230, 28);
        getContentPane().add(cmbRole);

        JButton btnSignUp = new JButton("REGISTER");
        styleBtn(btnSignUp);
        btnSignUp.setBounds(190, 320, 110, 36);
        getContentPane().add(btnSignUp);

        JButton btnCancel = new JButton("CANCEL");
        styleBtn(btnCancel);
        btnCancel.setBounds(310, 320, 110, 36);
        getContentPane().add(btnCancel);

        btnCancel.addActionListener(e -> dispose());

        btnSignUp.addActionListener(e -> {
            String full = txtFullName.getText().trim();
            String user = txtUsername.getText().trim();
            String pass = new String(txtPassword.getPassword());
            String conf = new String(txtConfirm.getPassword());
            String role = (String) cmbRole.getSelectedItem();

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
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Could not register. Check DB connection.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(Theme.BODY);
        lbl.setBounds(x, y, 130, 24);
        getContentPane().add(lbl);
    }

    private void styleBtn(JButton b) {
        b.setBackground(Theme.PINK_PRIMARY);
        b.setForeground(Theme.TEXT_DARK);
        b.setFont(Theme.BTN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }
}
