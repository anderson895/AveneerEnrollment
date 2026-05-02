package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.dao.SubjectDAO;
import enrollment.model.Student;
import enrollment.model.Subject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SubjectsFrame extends javax.swing.JFrame {

    private final SubjectDAO dao = new SubjectDAO();
    private DefaultTableModel model;
    private JComboBox<String> cmbGrade, cmbStrand, cmbSem;

    private final Student lockedStudent; // when opened from student dashboard

    public SubjectsFrame(Student studentOrNull) {
        this.lockedStudent = studentOrNull;
        initComponents();
        setLocationRelativeTo(null);
        if (lockedStudent != null) loadForLockedStudent();
        else load();
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Subjects");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(820, 520);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JLabel title = new JLabel("Subjects per Strand / Grade / Semester");
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 10, 800, 32);
        add(title);

        JLabel l1 = new JLabel("Grade:"); l1.setFont(Theme.BODY); l1.setBounds(20, 60, 60, 24); add(l1);
        cmbGrade = new JComboBox<>(new String[]{"All","11","12"});
        cmbGrade.setBounds(80, 60, 100, 26); add(cmbGrade);

        JLabel l2 = new JLabel("Strand:"); l2.setFont(Theme.BODY); l2.setBounds(200, 60, 60, 24); add(l2);
        cmbStrand = new JComboBox<>(new String[]{"All","STEM","ABM","HUMSS","ICT"});
        cmbStrand.setBounds(260, 60, 130, 26); add(cmbStrand);

        JLabel l3 = new JLabel("Semester:"); l3.setFont(Theme.BODY); l3.setBounds(410, 60, 80, 24); add(l3);
        cmbSem = new JComboBox<>(new String[]{"All","1","2"});
        cmbSem.setBounds(490, 60, 100, 26); add(cmbSem);

        JButton btnFilter = new JButton("Filter");
        styleBtn(btnFilter);
        btnFilter.setBounds(610, 58, 90, 30); add(btnFilter);

        JButton btnReset = new JButton("Reset");
        styleBtn(btnReset);
        btnReset.setBounds(710, 58, 90, 30); add(btnReset);

        model = new DefaultTableModel(new Object[]{
            "ID","Subject Name","Category","Grade","Strand","Sem"
        }, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(24);
        table.setFont(Theme.BODY);
        table.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        table.getTableHeader().setFont(Theme.BTN);
        table.getColumnModel().getColumn(0).setMaxWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(330);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 100, 780, 360);
        add(sp);

        if (lockedStudent != null) {
            cmbGrade.setSelectedItem(lockedStudent.getGradeLevel());
            cmbStrand.setSelectedItem(lockedStudent.getStrand());
            cmbGrade.setEnabled(false);
            cmbStrand.setEnabled(false);
        }

        btnFilter.addActionListener(e -> load());
        btnReset.addActionListener(e -> {
            if (lockedStudent == null) {
                cmbGrade.setSelectedIndex(0);
                cmbStrand.setSelectedIndex(0);
            }
            cmbSem.setSelectedIndex(0);
            load();
        });
    }

    private void loadForLockedStudent() {
        StudentDAO sd = new StudentDAO();
        Student fresh = sd.findByUserId(lockedStudent.getUserId());
        if (fresh != null) {
            cmbGrade.setSelectedItem(fresh.getGradeLevel());
            cmbStrand.setSelectedItem(fresh.getStrand());
        }
        load();
    }

    private void load() {
        String g = (String) cmbGrade.getSelectedItem();
        String s = (String) cmbStrand.getSelectedItem();
        String sm = (String) cmbSem.getSelectedItem();
        if ("All".equals(g)) g = null;
        if ("All".equals(s)) s = null;
        if ("All".equals(sm)) sm = null;
        model.setRowCount(0);
        List<Subject> list = dao.findBy(g, s, sm);
        for (Subject sub : list) {
            model.addRow(new Object[]{
                sub.getSubjectId(),
                sub.getSubjectName(),
                sub.getCategory(),
                sub.getGradeLevel(),
                sub.getStrand(),
                sub.getSemester()
            });
        }
    }

    private void styleBtn(JButton b) {
        b.setBackground(Theme.PINK_PRIMARY);
        b.setForeground(Theme.TEXT_DARK);
        b.setFont(Theme.BTN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }
}
