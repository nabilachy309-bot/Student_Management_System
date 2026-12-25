import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddAdminWindow extends JFrame {
    public AddAdminWindow(JFrame parent) {
        Ui.configure(this, "Add Admin", 650, 500); setLocationRelativeTo(parent);
        JPanel panel = Ui.panel(); panel.setLayout(new GridLayout(4, 2, 10, 10));
        JTextField mail = new JTextField(), role = new JTextField();
        JPasswordField password = new JPasswordField();
        panel.add(new JLabel("Email")); panel.add(mail);
        panel.add(new JLabel("Password")); panel.add(password);
        panel.add(new JLabel("Role")); panel.add(role);
        JButton save = new JButton("Add Admin"); panel.add(new JLabel()); panel.add(save);
        setContentPane(panel);
        save.addActionListener(e -> {
            String email = mail.getText().trim(), pass = new String(password.getPassword()),
                   adminRole = role.getText().trim();
            if (email.isEmpty() || pass.isEmpty() || adminRole.isEmpty()) {
                Ui.warning(this, "All fields are required."); return;
            }
            try (Connection connection = Database.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO admin(password,role,mail) VALUES(?,?,?)")) {
                statement.setString(1, pass); statement.setString(2, adminRole); statement.setString(3, email);
                statement.executeUpdate(); Ui.success(this, "Admin added successfully.");
                mail.setText(""); password.setText(""); role.setText("");
            } catch (Exception ex) { Ui.error(this, ex.getMessage()); }
        });
        setVisible(true);
    }
}
