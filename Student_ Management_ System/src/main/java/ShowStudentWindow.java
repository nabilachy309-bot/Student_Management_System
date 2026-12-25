import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.sql.*;

public class ShowStudentWindow extends JFrame {
    private final JTextField search = new JTextField(30);
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"ID", "Name", "Department", "Contact", "Address"}, 0);

    public ShowStudentWindow(JFrame parent) {
        Ui.configure(this, "Show Student", 950, 600); setLocationRelativeTo(parent);
        JPanel top = Ui.panel(); top.add(new JLabel("Search name:")); top.add(search);
        JButton searchButton = new JButton("Search"), allButton = new JButton("Show All");
        top.add(searchButton); top.add(allButton);
        setLayout(new BorderLayout()); add(top, BorderLayout.NORTH); add(Ui.table(model), BorderLayout.CENTER);
        searchButton.addActionListener(e -> load(false)); allButton.addActionListener(e -> load(true));
        load(true); setVisible(true);
    }

    private void load(boolean all) {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection()) {
            PreparedStatement statement;
            if (all || search.getText().trim().isEmpty()) {
                statement = connection.prepareStatement(
                    "SELECT student_id,name,department,contact,address FROM student ORDER BY student_id");
            } else {
                statement = connection.prepareStatement(
                    "SELECT student_id,name,department,contact,address FROM student WHERE name LIKE ? ORDER BY student_id");
                statement.setString(1, "%" + search.getText().trim() + "%");
            }
            try (statement; ResultSet result = statement.executeQuery()) {
                while (result.next()) model.addRow(new Object[]{
                    result.getInt(1), result.getString(2), result.getString(3), result.getString(4), result.getString(5)});
            }
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
