import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudentWindow extends JFrame {
    public AddStudentWindow(JFrame parent) {
        Ui.configure(this, "Add Student", 650, 500);
        setLocationRelativeTo(parent);
        javax.swing.JPanel panel = Ui.panel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        JTextField name = new JTextField();
        JTextField department = new JTextField();
        JTextField contact = new JTextField();
        JTextField address = new JTextField();
        panel.add(new JLabel("Name")); panel.add(name);
        panel.add(new JLabel("Department")); panel.add(department);
        panel.add(new JLabel("Contact")); panel.add(contact);
        panel.add(new JLabel("Address")); panel.add(address);
        JButton save = new JButton("Add Student");
        panel.add(new JLabel()); panel.add(save);
        setContentPane(panel);
        save.addActionListener(e -> {
            if (name.getText().trim().isEmpty() || department.getText().trim().isEmpty()) {
                Ui.warning(this, "Name and Department are required."); return;
            }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO student(name,department,contact,address) VALUES(?,?,?,?)")) {
                statement.setString(1, name.getText().trim());
                statement.setString(2, department.getText().trim());
                statement.setString(3, contact.getText().trim());
                statement.setString(4, address.getText().trim());
                statement.executeUpdate();
                Ui.success(this, "Student added successfully.");
                name.setText(""); department.setText(""); contact.setText(""); address.setText("");
            } catch (Exception ex) { Ui.error(this, ex.getMessage()); }
        });
        setVisible(true);
    }
}
