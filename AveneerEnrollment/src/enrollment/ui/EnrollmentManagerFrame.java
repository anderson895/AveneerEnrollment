package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EnrollmentManagerFrame extends javax.swing.JFrame {

    private final StudentDAO dao = new StudentDAO();
    private DefaultTableModel model;
    private JTable table;

    private JTextField txtLrn, txtFirst, txtLast, txtMiddle, txtBirth,
                       txtAddress, txtContact, txtEmail, txtSchoolYear;
    private JComboBox<String> cmbGender, cmbGrade, cmbStrand, cmbType;
    private int selectedId = -1;

    public EnrollmentManagerFrame() {
        initComponents();
        setLocationRelativeTo(null);
        loadTable();
    }

    private void initComponents() {
        setTitle("Aveneer SHS - Manage Enrollment (CRUD)");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1080, 640);
        getContentPane().setBackground(Theme.BG_LIGHT);
        setLayout(null);

        JLabel title = new JLabel("Enrollment Records (CRUD)");
        title.setFont(Theme.H1);
        title.setForeground(Theme.PINK_DARK);
        title.setBounds(20, 10, 600, 32);
        add(title);

        // -------- table --------
        model = new DefaultTableModel(new Object[]{
                "ID","LRN","Full Name","Gender","Grade","Strand","Type","SY"
        }, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(22);
        table.setFont(Theme.BODY);
        table.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        table.getTableHeader().setFont(Theme.BTN);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 55, 1030, 220);
        add(sp);

        // -------- form fields --------
        JPanel formPanel = new JPanel(null);
        formPanel.setBackground(Theme.BG_PANEL);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Theme.PINK_DARK), "Student Form"));
        formPanel.setBounds(20, 290, 750, 290);
        add(formPanel);

        int x1 = 20, x2 = 130, x3 = 280, x4 = 400, x5 = 540, x6 = 640;

        addLbl(formPanel, "LRN:", x1, 30);
        txtLrn = new JTextField(); txtLrn.setBounds(x2, 30, 130, 26); formPanel.add(txtLrn);
        addLbl(formPanel, "First Name:", x3, 30);
        txtFirst = new JTextField(); txtFirst.setBounds(x4, 30, 130, 26); formPanel.add(txtFirst);
        addLbl(formPanel, "Last Name:", x5, 30);
        txtLast = new JTextField(); txtLast.setBounds(x6, 30, 90, 26); formPanel.add(txtLast);

        addLbl(formPanel, "Middle Name:", x1, 65);
        txtMiddle = new JTextField(); txtMiddle.setBounds(x2, 65, 130, 26); formPanel.add(txtMiddle);
        addLbl(formPanel, "Gender:", x3, 65);
        cmbGender = new JComboBox<>(new String[]{"Male","Female"});
        cmbGender.setBounds(x4, 65, 130, 26); formPanel.add(cmbGender);
        addLbl(formPanel, "Birthdate:", x5, 65);
        txtBirth = new JTextField(); txtBirth.setBounds(x6, 65, 90, 26);
        txtBirth.setToolTipText("yyyy-MM-dd");
        formPanel.add(txtBirth);

        addLbl(formPanel, "Address:", x1, 100);
        txtAddress = new JTextField(); txtAddress.setBounds(x2, 100, 280, 26); formPanel.add(txtAddress);
        addLbl(formPanel, "Contact:", x4 + 30, 100);
        txtContact = new JTextField(); txtContact.setBounds(x5, 100, 190, 26); formPanel.add(txtContact);

        addLbl(formPanel, "Email:", x1, 135);
        txtEmail = new JTextField(); txtEmail.setBounds(x2, 135, 280, 26); formPanel.add(txtEmail);
        addLbl(formPanel, "School Yr:", x4 + 30, 135);
        txtSchoolYear = new JTextField(); txtSchoolYear.setBounds(x5, 135, 190, 26);
        txtSchoolYear.setToolTipText("e.g. 2026-2027");
        formPanel.add(txtSchoolYear);

        addLbl(formPanel, "Grade:", x1, 175);
        cmbGrade = new JComboBox<>(new String[]{"11","12"});
        cmbGrade.setBounds(x2, 175, 80, 26); formPanel.add(cmbGrade);
        addLbl(formPanel, "Strand:", x1 + 220, 175);
        cmbStrand = new JComboBox<>(new String[]{"STEM","ABM","HUMSS","ICT"});
        cmbStrand.setBounds(x1 + 280, 175, 130, 26); formPanel.add(cmbStrand);
        addLbl(formPanel, "Enrollee Type:", x5 - 100, 175);
        cmbType = new JComboBox<>(new String[]{"New Enrollee","Continuing","Transferee"});
        cmbType.setBounds(x5, 175, 190, 26); formPanel.add(cmbType);

        // -------- action buttons --------
        JButton btnNew = new JButton("New / Clear");
        JButton btnSave = new JButton("Save (Add)");
        JButton btnUpdate = new JButton("Update");
        JButton btnArchive = new JButton("Archive");
        JButton btnSearch = new JButton("Search");
        JButton btnRefresh = new JButton("Refresh");
        JTextField txtSearch = new JTextField();
        txtSearch.setBounds(800, 290, 220, 28);
        txtSearch.setToolTipText("Search LRN / Name / Strand");
        add(txtSearch);

        styleBtn(btnSearch);  btnSearch.setBounds(800, 325, 220, 32);  add(btnSearch);
        styleBtn(btnNew);     btnNew.setBounds(800, 365, 220, 32);     add(btnNew);
        styleBtn(btnSave);    btnSave.setBounds(800, 400, 220, 32);    add(btnSave);
        styleBtn(btnUpdate);  btnUpdate.setBounds(800, 435, 220, 32);  add(btnUpdate);
        styleBtn(btnArchive); btnArchive.setBounds(800, 470, 220, 32);
        btnArchive.setBackground(new Color(255, 153, 170));            add(btnArchive);
        styleBtn(btnRefresh); btnRefresh.setBounds(800, 505, 220, 32); add(btnRefresh);

        JLabel info = new JLabel(
            "<html><i>Note: 'Archive' acts as soft delete (not removed). "
          + "Permanent delete is only allowed in the Archive screen.</i></html>");
        info.setForeground(Theme.TEXT_DARK);
        info.setBounds(800, 540, 240, 60);
        add(info);

        // -------- listeners --------
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                fillFromTable(table.getSelectedRow());
            }
        });

        btnNew.addActionListener(e -> clearFields());

        btnSave.addActionListener(e -> {
            Student s = readForm();
            if (!validate(s)) return;
            int id = dao.insert(s);
            if (id > 0) {
                JOptionPane.showMessageDialog(this, "Student added.");
                clearFields();
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId <= 0) {
                JOptionPane.showMessageDialog(this, "Select a row first.");
                return;
            }
            Student s = readForm();
            s.setStudentId(selectedId);
            if (!validate(s)) return;
            if (dao.update(s)) {
                JOptionPane.showMessageDialog(this, "Updated.");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnArchive.addActionListener(e -> {
            if (selectedId <= 0) {
                JOptionPane.showMessageDialog(this, "Select a row first.");
                return;
            }
            int c = JOptionPane.showConfirmDialog(this,
                    "Move this student to Archive?\n(Record stays - not permanently deleted.)",
                    "Confirm", JOptionPane.YES_NO_OPTION);
            if (c == JOptionPane.YES_OPTION && dao.archive(selectedId)) {
                JOptionPane.showMessageDialog(this, "Archived.");
                clearFields();
                loadTable();
            }
        });

        btnSearch.addActionListener(e -> {
            String kw = txtSearch.getText().trim();
            if (kw.isEmpty()) { loadTable(); return; }
            populate(dao.search(kw));
        });

        btnRefresh.addActionListener(e -> { txtSearch.setText(""); loadTable(); });
    }

    private boolean validate(Student s) {
        if (s.getFirstName().isEmpty() || s.getLastName().isEmpty()) {
            JOptionPane.showMessageDialog(this, "First and Last name required.",
                    "Missing", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void addLbl(JPanel p, String t, int x, int y) {
        JLabel l = new JLabel(t);
        l.setFont(Theme.BODY);
        l.setBounds(x, y, 110, 22);
        p.add(l);
    }

    private void styleBtn(JButton b) {
        b.setBackground(Theme.PINK_PRIMARY);
        b.setForeground(Theme.TEXT_DARK);
        b.setFont(Theme.BTN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(Theme.PINK_DARK, 1));
    }

    private void loadTable() {
        populate(dao.findAll(false));
    }

    private void populate(List<Student> list) {
        model.setRowCount(0);
        for (Student s : list) {
            model.addRow(new Object[]{
                s.getStudentId(),
                s.getLrn(),
                s.getFullName(),
                s.getGender(),
                s.getGradeLevel(),
                s.getStrand(),
                s.getEnrolleeType(),
                s.getSchoolYear()
            });
        }
    }

    private void fillFromTable(int row) {
        selectedId = (Integer) model.getValueAt(row, 0);
        // For brevity we re-fetch from DB via search by LRN if available; otherwise use row
        Object lrn = model.getValueAt(row, 1);
        Object grade = model.getValueAt(row, 4);
        Object strand = model.getValueAt(row, 5);
        Object type = model.getValueAt(row, 6);
        Object sy = model.getValueAt(row, 7);
        Object gender = model.getValueAt(row, 3);
        String full = String.valueOf(model.getValueAt(row, 2));
        String[] parts = full.split(" ", 3);

        txtLrn.setText(lrn == null ? "" : lrn.toString());
        txtFirst.setText(parts.length > 0 ? parts[0] : "");
        txtMiddle.setText(parts.length > 2 ? parts[1] : "");
        txtLast.setText(parts.length > 1 ? parts[parts.length - 1] : "");
        if (gender != null) cmbGender.setSelectedItem(gender.toString());
        if (grade != null) cmbGrade.setSelectedItem(grade.toString());
        if (strand != null) cmbStrand.setSelectedItem(strand.toString());
        if (type != null) cmbType.setSelectedItem(type.toString());
        txtSchoolYear.setText(sy == null ? "" : sy.toString());
    }

    private Student readForm() {
        Student s = new Student();
        s.setLrn(txtLrn.getText().trim());
        s.setFirstName(txtFirst.getText().trim());
        s.setLastName(txtLast.getText().trim());
        s.setMiddleName(txtMiddle.getText().trim());
        s.setGender((String) cmbGender.getSelectedItem());
        s.setBirthdate(txtBirth.getText().trim().isEmpty() ? null : txtBirth.getText().trim());
        s.setAddress(txtAddress.getText().trim());
        s.setContact(txtContact.getText().trim());
        s.setEmail(txtEmail.getText().trim());
        s.setGradeLevel((String) cmbGrade.getSelectedItem());
        s.setStrand((String) cmbStrand.getSelectedItem());
        s.setEnrolleeType((String) cmbType.getSelectedItem());
        s.setSchoolYear(txtSchoolYear.getText().trim());
        return s;
    }

    private void clearFields() {
        selectedId = -1;
        txtLrn.setText(""); txtFirst.setText(""); txtLast.setText("");
        txtMiddle.setText(""); txtBirth.setText("");
        txtAddress.setText(""); txtContact.setText(""); txtEmail.setText("");
        txtSchoolYear.setText("");
        cmbGender.setSelectedIndex(0);
        cmbGrade.setSelectedIndex(0);
        cmbStrand.setSelectedIndex(0);
        cmbType.setSelectedIndex(0);
        table.clearSelection();
    }
}
