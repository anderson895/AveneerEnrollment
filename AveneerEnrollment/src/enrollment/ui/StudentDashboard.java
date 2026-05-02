package enrollment.ui;

import enrollment.model.Student;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends javax.swing.JFrame {

    private final Student student;

    public StudentDashboard(Student student) {
        this.student = student;
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Student Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 480);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JPanel header = new JPanel(null);
        header.setBackground(Theme.PINK_PRIMARY);
        header.setBounds(0, 0, 700, 90);
        add(header);

        JLabel logo = new JLabel();
        ImageIcon icon = Theme.logo(70, 70);
        if (icon != null) logo.setIcon(icon);
        logo.setBounds(15, 10, 70, 70);
        header.add(logo);

        JLabel hTitle = new JLabel("Student Dashboard");
        hTitle.setFont(Theme.H1);
        hTitle.setForeground(Theme.TEXT_DARK);
        hTitle.setBounds(100, 10, 500, 32);
        header.add(hTitle);

        JLabel hUser = new JLabel(student.welcomeMessage());
        hUser.setFont(Theme.BODY);
        hUser.setForeground(Theme.TEXT_DARK);
        hUser.setBounds(100, 48, 580, 22);
        header.add(hUser);

        JLabel section = new JLabel("My Information");
        section.setFont(Theme.H2);
        section.setForeground(Theme.PINK_DARK);
        section.setBounds(40, 110, 300, 28);
        add(section);

        JButton btnView = new JButton("View My Enrollment Info");
        styleBtn(btnView);
        btnView.setBounds(40, 160, 280, 60);
        add(btnView);

        JButton btnSubjects = new JButton("View My Subjects");
        styleBtn(btnSubjects);
        btnSubjects.setBounds(360, 160, 280, 60);
        add(btnSubjects);

        JButton btnLogout = new JButton("Logout");
        styleBtn(btnLogout);
        btnLogout.setBackground(new Color(255, 153, 170));
        btnLogout.setBounds(40, 240, 600, 50);
        add(btnLogout);

        JTextArea note = new JTextArea(
            "Note: You can only VIEW your information.\n"
          + "Editing is restricted to the school admin.\n"
          + "If your details are incorrect, please contact the registrar.");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        note.setBackground(Theme.BG_PANEL);
        note.setEditable(false);
        note.setLineWrap(true);
        note.setWrapStyleWord(true);
        note.setBorder(BorderFactory.createLineBorder(Theme.PINK_PRIMARY, 1));
        note.setBounds(40, 310, 600, 90);
        add(note);

        btnView.addActionListener(e -> new ViewInfoFrame(student).setVisible(true));
        btnSubjects.addActionListener(e -> new SubjectsFrame(student).setVisible(true));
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
