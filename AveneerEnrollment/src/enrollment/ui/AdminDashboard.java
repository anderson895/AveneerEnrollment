package enrollment.ui;

import enrollment.model.Admin;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends javax.swing.JFrame {

    private final Admin admin;

    public AdminDashboard(Admin admin) {
        this.admin = admin;
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Admin Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(720, 520);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JPanel header = new JPanel(null);
        header.setBackground(Theme.PINK_PRIMARY);
        header.setBounds(0, 0, 720, 90);
        add(header);

        JLabel logo = new JLabel();
        ImageIcon icon = Theme.logo(70, 70);
        if (icon != null) logo.setIcon(icon);
        logo.setBounds(15, 10, 70, 70);
        header.add(logo);

        JLabel hTitle = new JLabel("Admin Dashboard");
        hTitle.setFont(Theme.H1);
        hTitle.setForeground(Theme.TEXT_DARK);
        hTitle.setBounds(100, 10, 400, 32);
        header.add(hTitle);

        JLabel hUser = new JLabel("Logged in: " + admin.getFullName());
        hUser.setFont(Theme.BODY);
        hUser.setForeground(Theme.TEXT_DARK);
        hUser.setBounds(100, 48, 500, 22);
        header.add(hUser);

        JLabel section = new JLabel("Manage System");
        section.setFont(Theme.H2);
        section.setForeground(Theme.PINK_DARK);
        section.setBounds(40, 110, 300, 28);
        add(section);

        JButton btnEnrollment = new JButton("Manage Enrollment (CRUD)");
        styleBtn(btnEnrollment);
        btnEnrollment.setBounds(40, 160, 300, 60);
        add(btnEnrollment);

        JButton btnArchive = new JButton("Archive / Deleted Records");
        styleBtn(btnArchive);
        btnArchive.setBounds(40, 240, 300, 60);
        add(btnArchive);

        JButton btnSubjects = new JButton("View Subjects");
        styleBtn(btnSubjects);
        btnSubjects.setBounds(360, 160, 300, 60);
        add(btnSubjects);

        JButton btnLogout = new JButton("Logout");
        styleBtn(btnLogout);
        btnLogout.setBackground(new Color(255, 153, 170));
        btnLogout.setBounds(360, 240, 300, 60);
        add(btnLogout);

        JTextArea note = new JTextArea(
            "CRUD: Create / Read / Update / Archive(soft delete) student records.\n"
          + "Permanent delete is allowed only from the Archive section.\n"
          + "Students cannot edit records - only Admin can.");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        note.setBackground(Theme.BG_PANEL);
        note.setEditable(false);
        note.setLineWrap(true);
        note.setWrapStyleWord(true);
        note.setBorder(BorderFactory.createLineBorder(Theme.PINK_PRIMARY, 1));
        note.setBounds(40, 330, 620, 100);
        add(note);

        btnEnrollment.addActionListener(e -> new EnrollmentManagerFrame().setVisible(true));
        btnArchive.addActionListener(e -> new ArchiveFrame().setVisible(true));
        btnSubjects.addActionListener(e -> new SubjectsFrame(null).setVisible(true));
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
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
