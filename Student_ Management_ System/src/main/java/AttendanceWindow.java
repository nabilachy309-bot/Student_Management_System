import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.*;

public class AttendanceWindow extends JFrame {
    private final JTextField sid = new JTextField(), cid = new JTextField(), date = new JTextField(), status = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Attendance ID", "Student ID", "Course ID", "Date", "Status"}, 0);

    public AttendanceWindow(JFrame parent) {
        Ui.configure(this, "Attendance", 950, 620); setLocationRelativeTo(parent);
        JPanel top = Ui.panel(); top.setLayout(new GridLayout(2, 5, 8, 8));
        top.add(new JLabel("Student ID")); top.add(sid); top.add(new JLabel("Course ID")); top.add(cid);
        top.add(new JLabel("Date YYYY-MM-DD")); top.add(date); top.add(new JLabel("Status")); top.add(status);
        JButton add = new JButton("Add Attendance"); top.add(add);
        setLayout(new BorderLayout()); add(top, BorderLayout.NORTH); add(Ui.table(model), BorderLayout.CENTER);
        add.addActionListener(e -> save()); load(); setVisible(true);
    }

    private void save() {
        try {
            int studentId = Integer.parseInt(sid.getText().trim());
            int courseId = Integer.parseInt(cid.getText().trim());
            String attendanceDate = date.getText().trim(), attendanceStatus = status.getText().trim();
            if (attendanceDate.isEmpty() || attendanceStatus.isEmpty()) {
                Ui.warning(this, "Date and Status are required."); return;
            }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO attendance(student_id,course_id,attendance_date,status) VALUES(?,?,?,?)")) {
                statement.setInt(1, studentId); statement.setInt(2, courseId);
                statement.setDate(3, java.sql.Date.valueOf(attendanceDate)); statement.setString(4, attendanceStatus);
                statement.executeUpdate(); Ui.success(this, "Attendance added.");
                sid.setText(""); cid.setText(""); date.setText(""); status.setText(""); load();
            }
        } catch (NumberFormatException ex) { Ui.warning(this, "Student ID and Course ID must be numbers."); }
        catch (IllegalArgumentException ex) { Ui.warning(this, "Date must use YYYY-MM-DD format."); }
        catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void load() {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT attendance_id, student_id, course_id, attendance_date, status FROM attendance ORDER BY attendance_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getInt(2), result.getInt(3), result.getDate(4), result.getString(5)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
