import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.sql.*;

public class ShowAdminWindow extends JFrame {
    public ShowAdminWindow(JFrame parent) {
        Ui.configure(this, "Show Admin", 850, 600); setLocationRelativeTo(parent);
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Admin ID", "Password", "Role", "Email"}, 0);
        setLayout(new BorderLayout()); add(Ui.table(model), BorderLayout.CENTER);
        try (Connection connection = Database.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(
                 "SELECT admin_id,password,role,mail FROM admin ORDER BY admin_id")) {
            while (result.next()) model.addRow(new Object[]{
                result.getInt(1), result.getString(2), result.getString(3), result.getString(4)});
        } catch (SQLException ex) { Ui.error(this, ex.getMessage()); }
        setVisible(true);
    }
}
