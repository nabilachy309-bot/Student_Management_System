import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

public final class Ui {
    public static final Color BLUE = new Color(107, 159, 201);
    public static final Color LIGHT_BLUE = new Color(217, 236, 255);

    private Ui() {}

    public static void configure(JFrame frame, String title, int width, int height) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setResizable(false);
        frame.getContentPane().setBackground(LIGHT_BLUE);
    }

    public static JPanel panel() {
        JPanel panel = new JPanel();
        panel.setBackground(LIGHT_BLUE);
        return panel;
    }

    public static JScrollPane table(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(24);
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(850, 350));
        table.putClientProperty("parentScrollPane", scrollPane);
        return scrollPane;
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void success(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void warning(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Input", JOptionPane.WARNING_MESSAGE);
    }

    public static void addPaddedBorder(JPanel panel) {
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }
}
