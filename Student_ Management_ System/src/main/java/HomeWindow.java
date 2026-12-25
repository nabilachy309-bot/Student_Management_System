import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.GridLayout;

public class HomeWindow extends JFrame {
    private final JFrame loginWindow;

    public HomeWindow(JFrame loginWindow, String email, String role) {
        this.loginWindow = loginWindow;
        Ui.configure(this, "Home - Student Management System", 1000, 750);
        setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent event) { logout(); }
        });

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem exit = new JMenuItem("Exit");
        logout.addActionListener(e -> logout());
        exit.addActionListener(e -> System.exit(0));
        file.add(logout);
        file.add(exit);

        JMenu data = new JMenu("Data");
        addMenu(data, "Add Student", () -> new AddStudentWindow(this));
        addMenu(data, "Enrollment", () -> new EnrollmentWindow(this));
        addMenu(data, "Result", () -> new ResultWindow(this));
        addMenu(data, "Course List", () -> new CourseWindow(this));
        addMenu(data, "Attendance", () -> new AttendanceWindow(this));

        JMenu view = new JMenu("View");
        addMenu(view, "Show Student", () -> new ShowStudentWindow(this));
        addMenu(view, "Show Admin", () -> new ShowAdminWindow(this));

        menuBar.add(file);
        menuBar.add(data);
        menuBar.add(view);
        JMenuItem operation = new JMenuItem("Operation");
        operation.addActionListener(e -> new OperationWindow(this));
        menuBar.add(operation);
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "Student Management System\n\nJava Swing + MySQL\nDatabase: student",
            "About", JOptionPane.INFORMATION_MESSAGE));
        menuBar.add(about);
        setJMenuBar(menuBar);

        JPanel main = Ui.panel();
        main.setLayout(new GridLayout(2, 5, 15, 15));
        String[][] buttons = {
            {"Add Student", "Add Student"}, {"Enrollment", "Enrollment"}, {"Result", "Result"},
            {"Course List", "Course List"}, {"Add Admin", "Add Admin"}, {"Attendance", "Attendance"},
            {"Show Student", "Show Student"}, {"Show Admin", "Show Admin"}, {"Operation", "Operation"},
            {"About", "About"}
        };
        for (String[] item : buttons) {
            javax.swing.JButton button = new javax.swing.JButton(item[0]);
            button.addActionListener(e -> openButton(item[1]));
            main.add(button);
        }
        add(main);
        setVisible(true);
    }

    private void addMenu(JMenu menu, String label, Runnable action) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(e -> action.run());
        menu.add(item);
    }

    private void openButton(String label) {
        switch (label) {
            case "Add Student" -> new AddStudentWindow(this);
            case "Enrollment" -> new EnrollmentWindow(this);
            case "Result" -> new ResultWindow(this);
            case "Course List" -> new CourseWindow(this);
            case "Add Admin" -> new AddAdminWindow(this);
            case "Attendance" -> new AttendanceWindow(this);
            case "Show Student" -> new ShowStudentWindow(this);
            case "Show Admin" -> new ShowAdminWindow(this);
            case "Operation" -> new OperationWindow(this);
            default -> JOptionPane.showMessageDialog(this,
                "Student Management System\nJava Swing + MySQL", "About", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void logout() {
        dispose();
        loginWindow.setVisible(true);
    }
}
