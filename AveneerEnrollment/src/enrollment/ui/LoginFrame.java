package enrollment.ui;

import enrollment.dao.UserDAO;
import enrollment.model.Admin;
import enrollment.model.Student;
import enrollment.model.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 540);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JLabel logo = new JLabel();
        ImageIcon icon = Theme.logo(110, 110);
        if (icon != null) logo.setIcon(icon);
        else { logo.setText("AVENEER"); logo.setHorizontalAlignment(SwingConstants.CENTER); }
        logo.setBounds(205, 20, 110, 110);
        add(logo);

        JLabel title = new JLabel("Aveneer Senior High School", SwingConstants.CENTER);
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 140, 480, 32);
        add(title);

        JLabel sub = new JLabel("Enrollment System - Login", SwingConstants.CENTER);
        sub.setFont(Theme.H2);
        sub.setForeground(Theme.TEXT_DARK);
        sub.setBounds(20, 175, 480, 26);
        add(sub);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(Theme.BODY);
        lblUser.setBounds(90, 230, 100, 24);
        add(lblUser);

        JTextField txtUsername = new JTextField();
        txtUsername.setFont(Theme.BODY);
        txtUsername.setBounds(180, 230, 240, 28);
        add(txtUsername);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(Theme.BODY);
        lblPass.setBounds(90, 275, 100, 24);
        add(lblPass);

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setFont(Theme.BODY);
        txtPassword.setBounds(180, 275, 240, 28);
        add(txtPassword);

        JLabel lblRole = new JLabel("Login as:");
        lblRole.setFont(Theme.BODY);
        lblRole.setBounds(90, 320, 100, 24);
        add(lblRole);

        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"ADMIN", "STUDENT"});
        cmbRole.setFont(Theme.BODY);
        cmbRole.setBounds(180, 320, 240, 28);
        add(cmbRole);

        JButton btnLogin = new JButton("LOGIN");
        styleBtn(btnLogin);
        btnLogin.setBounds(180, 380, 110, 38);
        add(btnLogin);

        JButton btnSignup = new JButton("SIGN UP");
        styleBtn(btnSignup);
        btnSignup.setBounds(310, 380, 110, 38);
        add(btnSignup);

        JLabel footer = new JLabel("(c) 2026 Aveneer SHS", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        footer.setForeground(Theme.TEXT_DARK);
        footer.setBounds(20, 460, 480, 18);
        add(footer);

        btnLogin.addActionListener(e -> {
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
        });

        btnSignup.addActionListener(e -> {
            new SignUpFrame().setVisible(true);
        });
    }

    private void styleBtn(JButton b) {
        b.setBackground(Theme.PINK_PRIMARY);
        b.setForeground(Theme.TEXT_DARK);
        b.setFont(Theme.BTN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }
}
