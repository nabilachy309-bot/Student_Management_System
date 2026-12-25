import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.*;

public class ResultWindow extends JFrame {
    private final JTextField sid = new JTextField(), cid = new JTextField(), marks = new JTextField(), grade = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Result ID", "Student ID", "Course ID", "Marks", "Grade"}, 0);

    public ResultWindow(JFrame parent) {
        Ui.configure(this, "Result", 900, 600); setLocationRelativeTo(parent);
        JPanel top = Ui.panel(); top.setLayout(new GridLayout(2, 4, 8, 8));
        top.add(new JLabel("Student ID")); top.add(sid);
        top.add(new JLabel("Course ID")); top.add(cid);
        top.add(new JLabel("Marks")); top.add(marks);
        top.add(new JLabel("Grade")); top.add(grade);
        JButton save = new JButton("Add Result"); top.add(save);
        setLayout(new BorderLayout()); add(top, BorderLayout.NORTH); add(Ui.table(model), BorderLayout.CENTER);
        save.addActionListener(e -> save());
        load(); setVisible(true);
    }

    private void save() {
        try {
            int studentId = Integer.parseInt(sid.getText().trim());
            int courseId = Integer.parseInt(cid.getText().trim());
            int mark = Integer.parseInt(marks.getText().trim());
            String value = grade.getText().trim();
            if (value.isEmpty()) { Ui.warning(this, "Enter grade."); return; }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO result(student_id,course_id,marks,grade) VALUES(?,?,?,?)")) {
                statement.setInt(1, studentId); statement.setInt(2, courseId);
                statement.setInt(3, mark); statement.setString(4, value);
                statement.executeUpdate(); Ui.success(this, "Result added.");
                sid.setText(""); cid.setText(""); marks.setText(""); grade.setText(""); load();
            }
        } catch (NumberFormatException ex) {
            Ui.warning(this, "Student ID, Course ID and Marks must be numbers.");
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void load() {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT result_id, student_id, course_id, marks, grade FROM result ORDER BY result_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getInt(2), result.getInt(3), result.getInt(4), result.getString(5)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
