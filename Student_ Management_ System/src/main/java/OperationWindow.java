import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.*;

public class OperationWindow extends JFrame {
    private final JTextField sid = new JTextField(), name = new JTextField(), department = new JTextField(),
                           contact = new JTextField(), address = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
        new Object[]{"ID", "Name", "Department", "Contact", "Address"}, 0);
    private final JTable table = new JTable(model);

    public OperationWindow(JFrame parent) {
        Ui.configure(this, "Operation", 850, 600); setLocationRelativeTo(parent);
        JPanel top = Ui.panel(); top.setLayout(new GridLayout(2, 5, 6, 6));
        top.add(new JLabel("Student ID")); top.add(new JLabel("Name")); top.add(new JLabel("Department"));
        top.add(new JLabel("Contact")); top.add(new JLabel("Address"));
        top.add(sid); top.add(name); top.add(department); top.add(contact); top.add(address);
        JPanel buttons = Ui.panel();
        JButton search = new JButton("Search"), update = new JButton("Update"), delete = new JButton("Delete"), clear = new JButton("Clear");
        for (JButton button : new JButton[]{search, update, delete, clear}) buttons.add(button);
        search.addActionListener(e -> search()); update.addActionListener(e -> update());
        delete.addActionListener(e -> delete()); clear.addActionListener(e -> clear());
        setLayout(new BorderLayout()); add(top, BorderLayout.NORTH); add(buttons, BorderLayout.CENTER);
        JScrollPane scroll = new JScrollPane(table);
        JPanel lower = Ui.panel(); lower.setLayout(new BorderLayout()); lower.add(scroll, BorderLayout.CENTER);
        add(lower, BorderLayout.SOUTH);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.getSelectedRow();
                sid.setText(String.valueOf(model.getValueAt(row, 0)));
                name.setText(String.valueOf(model.getValueAt(row, 1)));
                department.setText(String.valueOf(model.getValueAt(row, 2)));
                contact.setText(String.valueOf(model.getValueAt(row, 3)));
                address.setText(String.valueOf(model.getValueAt(row, 4)));
            }
        });
        load(); setVisible(true);
    }

    private void search() {
        try {
            int id = Integer.parseInt(sid.getText().trim());
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "SELECT student_id,name,department,contact,address FROM student WHERE student_id=?")) {
                statement.setInt(1, id);
                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        name.setText(result.getString("name")); department.setText(result.getString("department"));
                        contact.setText(result.getString("contact")); address.setText(result.getString("address"));
                    } else Ui.warning(this, "Student not found.");
                }
            }
        } catch (NumberFormatException ex) { Ui.warning(this, "Student ID must be a number."); }
        catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void update() {
        try {
            int id = Integer.parseInt(sid.getText().trim());
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "UPDATE student SET name=?, department=?, contact=?, address=? WHERE student_id=?")) {
                statement.setString(1, name.getText().trim()); statement.setString(2, department.getText().trim());
                statement.setString(3, contact.getText().trim()); statement.setString(4, address.getText().trim());
                statement.setInt(5, id);
                if (statement.executeUpdate() > 0) { Ui.success(this, "Student updated successfully."); load(); }
                else Ui.warning(this, "Student ID not found.");
            }
        } catch (NumberFormatException ex) { Ui.warning(this, "Enter a valid Student ID."); }
        catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void delete() {
        int id;
        try { id = Integer.parseInt(sid.getText().trim()); }
        catch (NumberFormatException ex) { Ui.warning(this, "Enter a valid Student ID."); return; }
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?",
            "Delete", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);
            try (Statement statement = connection.createStatement()) {
                String[] tables = {"timetable", "enrollment", "attendance", "result"};
                for (String tableName : tables) {
                    try (PreparedStatement delete = connection.prepareStatement(
                        "DELETE FROM " + tableName + " WHERE student_id=?")) {
                        delete.setInt(1, id); delete.executeUpdate();
                    }
                }
                try (PreparedStatement delete = connection.prepareStatement("DELETE FROM student WHERE student_id=?")) {
                    delete.setInt(1, id);
                    if (delete.executeUpdate() > 0) {
                        connection.commit(); Ui.success(this, "Student deleted successfully."); clear(); load();
                    } else {
                        connection.rollback(); Ui.warning(this, "Student ID not found.");
                    }
                }
            } catch (SQLException ex) { connection.rollback(); throw ex; }
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }

    private void clear() {
        sid.setText(""); name.setText(""); department.setText(""); contact.setText(""); address.setText("");
        table.clearSelection();
    }

    private void load() {
        model.setRowCount(0);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT student_id,name,department,contact,address FROM student ORDER BY student_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getString(2), result.getString(3), result.getString(4), result.getString(5)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
    }
}
