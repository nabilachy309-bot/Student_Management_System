import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/student";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Database() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void setupRequiredTables() throws SQLException {
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS unit (
                    unit_id INT AUTO_INCREMENT PRIMARY KEY,
                    unit_name VARCHAR(100) NOT NULL,
                    department VARCHAR(50) NOT NULL
                )
                """);
            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS timetable (
                    timetable_id INT AUTO_INCREMENT PRIMARY KEY,
                    student_id INT NOT NULL,
                    unit_id INT NOT NULL,
                    day VARCHAR(20) NOT NULL,
                    time VARCHAR(30) NOT NULL,
                    room VARCHAR(30),
                    FOREIGN KEY (student_id) REFERENCES student(student_id)
                        ON DELETE CASCADE ON UPDATE CASCADE,
                    FOREIGN KEY (unit_id) REFERENCES unit(unit_id)
                        ON DELETE CASCADE ON UPDATE CASCADE
                )
                """);
        }
    }
}
