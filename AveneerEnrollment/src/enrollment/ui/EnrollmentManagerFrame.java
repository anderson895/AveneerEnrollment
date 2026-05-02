package enrollment.ui;

import enrollment.dao.StudentDAO;
import enrollment.model.Student;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class EnrollmentManagerFrame extends javax.swing.JFrame {

    private final StudentDAO dao = new StudentDAO();
    private DefaultTableModel model;
    private int selectedId = -1;

    public EnrollmentManagerFrame() {
        initComponents();
        buildTable();
        buildFormPanel();
        applyTheme();
        wireSelection();
        setLocationRelativeTo(null);
        loadTable();
    }

    private void buildTable() {
        tblStudents = new javax.swing.JTable();
        tblStudents.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        tblStudents.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "LRN", "Full Name", "Gender", "Grade", "Strand", "Type", "School Year"}
        ) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        });
        tblStudents.setRowHeight(24);
        tblStudents.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollPane.setViewportView(tblStudents);
    }

    private void buildFormPanel() {
        pnlForm.setLayout(null);

        txtLrn = new javax.swing.JTextField();
        txtFirst = new javax.swing.JTextField();
        txtMiddle = new javax.swing.JTextField();
        txtLast = new javax.swing.JTextField();
        txtBirth = new javax.swing.JTextField();
        txtBirth.setToolTipText("yyyy-MM-dd");
        txtAddress = new javax.swing.JTextField();
        txtContact = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtSchoolYear = new javax.swing.JTextField();

        cmbGender = new javax.swing.JComboBox<>(new String[]{"", "Male", "Female"});
        cmbGrade = new javax.swing.JComboBox<>(new String[]{"", "11", "12"});
        cmbStrand = new javax.swing.JComboBox<>(new String[]{"", "STEM", "ABM", "HUMSS", "ICT"});
        cmbType = new javax.swing.JComboBox<>(new String[]{"", "New", "Old", "Transferee"});

        addField("LRN:",         15,  20, txtLrn,        120, 200);
        addField("First Name:",  340, 20, txtFirst,      440, 140);
        addField("Middle:",      590, 20, txtMiddle,     655,  80);

        addField("Last Name:",   15,  55, txtLast,       120, 200);
        addField("Birthdate:",   340, 55, txtBirth,      440, 140);
        addCombo("Gender:",      590, 55, cmbGender,     650,  85);

        addField("Address:",     15,  90, txtAddress,    120, 460);
        addField("Contact:",     590, 90, txtContact,    655,  80);

        addField("Email:",       15, 125, txtEmail,      120, 460);

        addCombo("Grade:",       15, 160, cmbGrade,      120,  80);
        addCombo("Strand:",     220, 160, cmbStrand,     280, 110);
        addCombo("Type:",       410, 160, cmbType,       460, 130);
        addField("School Year:",605, 160, txtSchoolYear, 685,  50);
    }

    private void addField(String text, int lblX, int y,
                          javax.swing.JTextField field, int fieldX, int fieldW) {
        javax.swing.JLabel lbl = new javax.swing.JLabel(text);
        lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        lbl.setBounds(lblX, y, fieldX - lblX - 2, 26);
        pnlForm.add(lbl);
        field.setBounds(fieldX, y, fieldW, 26);
        pnlForm.add(field);
    }

    private void addCombo(String text, int lblX, int y,
                          javax.swing.JComboBox<String> combo, int cmbX, int cmbW) {
        javax.swing.JLabel lbl = new javax.swing.JLabel(text);
        lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        lbl.setBounds(lblX, y, cmbX - lblX - 2, 26);
        pnlForm.add(lbl);
        combo.setBounds(cmbX, y, cmbW, 26);
        pnlForm.add(combo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        pnlForm = new javax.swing.JPanel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnNew = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnArchive = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Aveneer SHS - Manage Enrollment (CRUD)");
        setBackground(new java.awt.Color(255, 228, 235));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(231, 84, 128));
        lblTitle.setText("Enrollment Records (CRUD)");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(20, 10, 600, 32);
        getContentPane().add(scrollPane);
        scrollPane.setBounds(20, 55, 1030, 220);

        pnlForm.setBackground(new java.awt.Color(255, 240, 245));
        getContentPane().add(pnlForm);
        pnlForm.setBounds(20, 290, 750, 290);

        txtSearch.setToolTipText("Search LRN / Name / Strand");
        getContentPane().add(txtSearch);
        txtSearch.setBounds(800, 290, 220, 28);

        btnSearch.setBackground(new java.awt.Color(255, 182, 193));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(70, 30, 50));
        btnSearch.setText("Search");
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        getContentPane().add(btnSearch);
        btnSearch.setBounds(800, 325, 220, 32);

        btnNew.setBackground(new java.awt.Color(255, 182, 193));
        btnNew.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNew.setForeground(new java.awt.Color(70, 30, 50));
        btnNew.setText("New / Clear");
        btnNew.setFocusPainted(false);
        btnNew.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewActionPerformed(evt);
            }
        });
        getContentPane().add(btnNew);
        btnNew.setBounds(800, 365, 220, 32);

        btnSave.setBackground(new java.awt.Color(255, 182, 193));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSave.setForeground(new java.awt.Color(70, 30, 50));
        btnSave.setText("Save (Add)");
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave);
        btnSave.setBounds(800, 400, 220, 32);

        btnUpdate.setBackground(new java.awt.Color(255, 182, 193));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(70, 30, 50));
        btnUpdate.setText("Update");
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        getContentPane().add(btnUpdate);
        btnUpdate.setBounds(800, 435, 220, 32);

        btnArchive.setBackground(new java.awt.Color(255, 153, 170));
        btnArchive.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnArchive.setForeground(new java.awt.Color(70, 30, 50));
        btnArchive.setText("Archive");
        btnArchive.setFocusPainted(false);
        btnArchive.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArchiveActionPerformed(evt);
            }
        });
        getContentPane().add(btnArchive);
        btnArchive.setBounds(800, 470, 220, 32);

        btnRefresh.setBackground(new java.awt.Color(255, 182, 193));
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(70, 30, 50));
        btnRefresh.setText("Refresh");
        btnRefresh.setFocusPainted(false);
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        getContentPane().add(btnRefresh);
        btnRefresh.setBounds(800, 505, 220, 32);

        lblInfo.setForeground(new java.awt.Color(70, 30, 50));
        lblInfo.setText("<html><i>Note: 'Archive' acts as soft delete (not removed). Permanent delete is only allowed in the Archive screen.</i></html>");
        getContentPane().add(lblInfo);
        lblInfo.setBounds(800, 540, 240, 60);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String kw = txtSearch.getText().trim();
        if (kw.isEmpty()) { loadTable(); return; }
        populate(dao.search(kw));
    }

    private void btnNewActionPerformed(java.awt.event.ActionEvent evt) {
        clearFields();
    }

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btnArchiveActionPerformed(java.awt.event.ActionEvent evt) {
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
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        txtSearch.setText("");
        loadTable();
    }

    private void applyTheme() {
        getContentPane().setBackground(Theme.BG_LIGHT);
        tblStudents.getTableHeader().setBackground(Theme.PINK_PRIMARY);
        tblStudents.getTableHeader().setFont(Theme.BTN);
        model = (DefaultTableModel) tblStudents.getModel();
        pnlForm.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Theme.PINK_DARK), "Student Form"));
    }

    private void wireSelection() {
        tblStudents.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && tblStudents.getSelectedRow() >= 0) {
                    fillFromTable(tblStudents.getSelectedRow());
                }
            }
        });
    }

    private boolean validate(Student s) {
        if (s.getFirstName().isEmpty() || s.getLastName().isEmpty()) {
            JOptionPane.showMessageDialog(this, "First and Last name required.",
                    "Missing", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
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
        tblStudents.clearSelection();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnArchive;
    private javax.swing.JButton btnNew;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables

    private javax.swing.JTable tblStudents;
    private javax.swing.JTextField txtLrn;
    private javax.swing.JTextField txtFirst;
    private javax.swing.JTextField txtMiddle;
    private javax.swing.JTextField txtLast;
    private javax.swing.JTextField txtBirth;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtSchoolYear;
    private javax.swing.JComboBox<String> cmbGender;
    private javax.swing.JComboBox<String> cmbGrade;
    private javax.swing.JComboBox<String> cmbStrand;
    private javax.swing.JComboBox<String> cmbType;
}
