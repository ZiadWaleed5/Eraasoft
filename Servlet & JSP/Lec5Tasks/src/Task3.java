import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Task3 {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEpdb1";
    private static final String USER = "hr";
    private static final String PASS = "1234";

    public static void main(String[] args) {
        String dropTeacher = "DROP TABLE Teacher";
        String dropLanguage = "DROP TABLE Language";

        String createLanguage = "CREATE TABLE Language (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100)" +
                ")";

        String createTeacher = "CREATE TABLE Teacher (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100), " +
                "salary NUMBER, " +
                "language_id NUMBER, " +
                "CONSTRAINT fk_teacher_language FOREIGN KEY (language_id) REFERENCES Language(id)" +
                ")";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            try {
                stmt.executeUpdate(dropTeacher);
            } catch (SQLException ignored) {}

            try {
                stmt.executeUpdate(dropLanguage);
            } catch (SQLException ignored) {}

            stmt.executeUpdate(createLanguage);
            System.out.println("Language table created.");

            stmt.executeUpdate(createTeacher);
            System.out.println("Teacher table created.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
