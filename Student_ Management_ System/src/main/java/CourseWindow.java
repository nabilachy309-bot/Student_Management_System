import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.*;

public class CourseWindow extends JFrame {
    private final JTextField name = new JTextField(), credit = new JTextField(), department = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"Course ID", "Course Name", "Credit", "Department"}, 0);

    public CourseWindow(JFrame parent) {
        Ui.configure(this, "Course List", 850, 600); setLocationRelativeTo(parent);
        JPanel top = Ui.panel(); top.setLayout(new GridLayout(2, 4, 8, 8));
        top.add(new JLabel("Course Name")); top.add(name); top.add(new JLabel("Credit"));
        top.add(credit); top.add(new JLabel("Department")); top.add(department);
        JButton add = new JButton("Add Course");
        top.add(add);
        setLayout(new BorderLayout()); add(top, BorderLayout.NORTH); add(Ui.table(model), BorderLayout.CENTER);
        add.addActionListener(e -> save()); load(); setVisible(true);
    }

    private void save() {
        try {
            int value = Integer.parseInt(credit.getText().trim());
            if (name.getText().trim().isEmpty() || department.getText().trim().isEmpty()) {
                Ui.warning(this, "Course name and department are required."); return;
            }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO course(course_name,credit,department) VALUES(?,?,?)")) {
                statement.setString(1, name.getText().trim()); statement.setInt(2, value);
                statement.setString(3, department.getText().trim()); statement.executeUpdate();
                Ui.success(this, "Course added."); name.setText(""); credit.setText(""); department.setText(""); load();
            }
        } catch (NumberFormatException ex) { Ui.warning(this, "Credit must be a number."); }
        catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void load() {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT course_id, course_name, credit, department FROM course ORDER BY course_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getString(2), result.getInt(3), result.getString(4)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
