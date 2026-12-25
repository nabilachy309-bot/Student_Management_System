import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginWindow extends JFrame {
    private final JTextField mail = new JTextField(20);
    private final JPasswordField password = new JPasswordField(20);

    public LoginWindow() {
        Ui.configure(this, "Login - Student Management System", 540, 460);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = Ui.panel();
        panel.setLayout(new BorderLayout());
        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(18f));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = Ui.panel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(12, 10, 12, 10);
        gc.gridx = 0;
        gc.gridy = 0;
        form.add(new JLabel("Email"), gc);
        gc.gridx = 1;
        form.add(mail, gc);
        gc.gridx = 0;
        gc.gridy = 1;
        form.add(new JLabel("Password"), gc);
        gc.gridx = 1;
        form.add(password, gc);

        JButton login = new JButton("Login");
        JButton cancel = new JButton("Cancel");
        JPanel buttons = Ui.panel();
        buttons.add(login);
        buttons.add(cancel);

        panel.add(form, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        setContentPane(panel);

        login.addActionListener(e -> login());
        cancel.addActionListener(e -> dispose());
        getRootPane().setDefaultButton(login);
        setVisible(true);
    }

    private void login() {
        String email = mail.getText().trim();
        String pass = new String(password.getPassword());
        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.", "Login", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String sql = "SELECT admin_id, mail, role FROM admin WHERE mail=? AND password=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, pass);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    setVisible(false);
                    new HomeWindow(this, result.getString("mail"), result.getString("role"));
                } else {
                    JOptionPane.showMessageDialog(this, "Password or email is invalid.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            Ui.error(this, e.getMessage());
        }
    }
}
