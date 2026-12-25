import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.*;

public class EnrollmentWindow extends JFrame {
    private final JTextField studentId = new JTextField();
    private final JTextField courseId = new JTextField();
    private final JTextField semester = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Enrollment ID", "Student ID", "Course ID", "Semester"}, 0);

    public EnrollmentWindow(JFrame parent) {
        Ui.configure(this, "Enrollment", 850, 600);
        setLocationRelativeTo(parent);
        JPanel top = Ui.panel();
        top.setLayout(new GridLayout(2, 4, 8, 8));
        top.add(new JLabel("Student ID")); top.add(studentId);
        top.add(new JLabel("Course ID")); top.add(courseId);
        top.add(new JLabel("Semester")); top.add(semester);
        JButton enroll = new JButton("Enroll"); top.add(enroll);
        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(Ui.table(model), BorderLayout.CENTER);
        enroll.addActionListener(e -> save());
        load();
        setVisible(true);
    }

    private void save() {
        try {
            int sid = Integer.parseInt(studentId.getText().trim());
            int cid = Integer.parseInt(courseId.getText().trim());
            String sem = semester.getText().trim();
            if (sem.isEmpty()) { Ui.warning(this, "Enter semester."); return; }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO enrollment(student_id,course_id,semester) VALUES(?,?,?)")) {
                statement.setInt(1, sid); statement.setInt(2, cid); statement.setString(3, sem);
                statement.executeUpdate();
                Ui.success(this, "Enrollment added.");
                studentId.setText(""); courseId.setText(""); semester.setText("");
                load();
            }
        } catch (NumberFormatException ex) {
            Ui.warning(this, "Student ID and Course ID must be numbers.");
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void load() {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT enrollment_id, student_id, course_id, semester FROM enrollment ORDER BY enrollment_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getInt(2), result.getInt(3), result.getString(4)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
