package enrollment.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * Static helper that opens a calendar dialog and returns the picked date as yyyy-MM-dd.
 * Pure utility class - no Swing components are exposed, so it cannot break the
 * NetBeans GUI Builder.
 *
 * Usage:
 *   String picked = DatePicker.pickDate(this, txtBirth.getText());
 *   if (picked != null) txtBirth.setText(picked);
 */
public final class DatePicker {

    private static final SimpleDateFormat ISO = new SimpleDateFormat("yyyy-MM-dd");
    private static final String[] MONTH_NAMES = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };
    private static final String[] DAY_HEADERS = { "S", "M", "T", "W", "T", "F", "S" };

    private DatePicker() {}

    /**
     * Opens a modal calendar dialog. Returns the picked date as yyyy-MM-dd,
     * the empty string "" if the user cleared the field, or null if cancelled
     * (dialog X-closed).
     */
    public static String pickDate(Component anchor, String currentYyyyMmDd) {
        final Calendar cal = Calendar.getInstance();
        if (currentYyyyMmDd != null && !currentYyyyMmDd.trim().isEmpty()) {
            try { cal.setTime(ISO.parse(currentYyyyMmDd.trim())); }
            catch (ParseException ignored) { /* keep today */ }
        }

        Window owner = (anchor == null) ? null : SwingUtilities.getWindowAncestor(anchor);
        final JDialog dlg;
        if (owner instanceof Frame) {
            dlg = new JDialog((Frame) owner, "Pick Date", true);
        } else if (owner instanceof Dialog) {
            dlg = new JDialog((Dialog) owner, "Pick Date", true);
        } else {
            dlg = new JDialog((Frame) null, "Pick Date", true);
        }
        dlg.setLayout(new BorderLayout(4, 4));
        dlg.getRootPane().setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        final String[] result = { null };

        final JLabel monthLabel = new JLabel("", SwingConstants.CENTER);
        monthLabel.setFont(monthLabel.getFont().deriveFont(Font.BOLD, 14f));
        JButton prev = new JButton("<");
        JButton next = new JButton(">");
        prev.setFocusPainted(false);
        next.setFocusPainted(false);

        JPanel header = new JPanel(new BorderLayout());
        header.add(prev, BorderLayout.WEST);
        header.add(monthLabel, BorderLayout.CENTER);
        header.add(next, BorderLayout.EAST);

        final JComboBox<String> cmbMonth = new JComboBox<>(MONTH_NAMES);
        final JSpinner spYear = new JSpinner(new SpinnerNumberModel(
                cal.get(Calendar.YEAR), 1900, 2100, 1));
        spYear.setEditor(new JSpinner.NumberEditor(spYear, "#"));
        JPanel mySel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        mySel.add(cmbMonth);
        mySel.add(spYear);

        final JPanel grid = new JPanel(new GridLayout(7, 7, 2, 2));

        final Runnable redraw = () -> {
            grid.removeAll();
            for (String d : DAY_HEADERS) {
                JLabel l = new JLabel(d, SwingConstants.CENTER);
                l.setFont(l.getFont().deriveFont(Font.BOLD));
                l.setForeground(new Color(231, 84, 128));
                grid.add(l);
            }
            Calendar c = (Calendar) cal.clone();
            c.set(Calendar.DAY_OF_MONTH, 1);
            int firstWeekday = c.get(Calendar.DAY_OF_WEEK);
            int daysInMonth = c.getActualMaximum(Calendar.DAY_OF_MONTH);
            for (int i = 1; i < firstWeekday; i++) grid.add(new JLabel(""));
            for (int day = 1; day <= daysInMonth; day++) {
                final int d = day;
                JButton b = new JButton(String.valueOf(day));
                b.setMargin(new Insets(2, 2, 2, 2));
                b.setFocusPainted(false);
                b.setBackground(new Color(255, 240, 245));
                b.addActionListener(e -> {
                    cal.set(Calendar.DAY_OF_MONTH, d);
                    result[0] = ISO.format(cal.getTime());
                    dlg.dispose();
                });
                grid.add(b);
            }
            monthLabel.setText(MONTH_NAMES[cal.get(Calendar.MONTH)] + " " + cal.get(Calendar.YEAR));
            cmbMonth.setSelectedIndex(cal.get(Calendar.MONTH));
            spYear.setValue(cal.get(Calendar.YEAR));
            grid.revalidate();
            grid.repaint();
        };

        prev.addActionListener(e -> { cal.add(Calendar.MONTH, -1); redraw.run(); });
        next.addActionListener(e -> { cal.add(Calendar.MONTH, 1); redraw.run(); });
        cmbMonth.addActionListener(e -> {
            int idx = cmbMonth.getSelectedIndex();
            if (idx >= 0 && idx != cal.get(Calendar.MONTH)) {
                cal.set(Calendar.MONTH, idx);
                redraw.run();
            }
        });
        spYear.addChangeListener(e -> {
            int y = (Integer) spYear.getValue();
            if (y != cal.get(Calendar.YEAR)) {
                cal.set(Calendar.YEAR, y);
                redraw.run();
            }
        });

        JButton today = new JButton("Today");
        JButton clear = new JButton("Clear");
        today.setFocusPainted(false);
        clear.setFocusPainted(false);
        today.addActionListener(e -> {
            Calendar t = Calendar.getInstance();
            result[0] = ISO.format(t.getTime());
            dlg.dispose();
        });
        clear.addActionListener(e -> {
            result[0] = "";
            dlg.dispose();
        });
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        south.add(today);
        south.add(clear);

        JPanel north = new JPanel(new BorderLayout(0, 4));
        north.add(header, BorderLayout.NORTH);
        north.add(mySel, BorderLayout.SOUTH);

        dlg.add(north, BorderLayout.NORTH);
        dlg.add(grid, BorderLayout.CENTER);
        dlg.add(south, BorderLayout.SOUTH);

        redraw.run();
        dlg.pack();
        dlg.setLocationRelativeTo(anchor);
        dlg.setVisible(true);

        return result[0];
    }
}
