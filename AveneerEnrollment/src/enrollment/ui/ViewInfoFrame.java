package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.*;
import java.awt.*;

public class ViewInfoFrame extends javax.swing.JFrame {

    private final Student loginStudent;

    public ViewInfoFrame(Student loginStudent) {
        this.loginStudent = loginStudent;
        initComponents();
        setLocationRelativeTo(null);
        loadInfo();
    }

    private JLabel lblName, lblLrn, lblGender, lblBirth, lblAddress,
                   lblContact, lblEmail, lblGrade, lblStrand, lblType, lblSY;

    private void initComponents() {
        setTitle("Aveneer SHS - My Information (Read Only)");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(560, 540);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JLabel title = new JLabel("My Enrollment Information");
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 15, 520, 32);
        add(title);

        JLabel sub = new JLabel("(Read-only. Contact admin for changes.)");
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        sub.setForeground(Theme.TEXT_DARK);
        sub.setBounds(20, 50, 520, 20);
        add(sub);

        lblName    = row("Full Name:",     85);
        lblLrn     = row("LRN:",          120);
        lblGender  = row("Gender:",       155);
        lblBirth   = row("Birthdate:",    190);
        lblAddress = row("Address:",      225);
        lblContact = row("Contact:",      260);
        lblEmail   = row("Email:",        295);
        lblGrade   = row("Grade Level:",  330);
        lblStrand  = row("Strand:",       365);
        lblType    = row("Enrollee Type:",400);
        lblSY      = row("School Year:",  435);

        JButton btnClose = new JButton("Close");
        btnClose.setBackground(Theme.PINK_PRIMARY);
        btnClose.setFont(Theme.BTN);
        btnClose.setForeground(Theme.TEXT_DARK);
        btnClose.setFocusPainted(false);
        btnClose.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
        btnClose.setBounds(220, 475, 120, 32);
        add(btnClose);
        btnClose.addActionListener(e -> dispose());
    }

    private JLabel row(String labelText, int y) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(Theme.BTN);
        lbl.setBounds(30, y, 130, 24);
        add(lbl);

        JLabel val = new JLabel("-");
        val.setFont(Theme.BODY);
        val.setBounds(170, y, 360, 24);
        add(val);
        return val;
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
}
