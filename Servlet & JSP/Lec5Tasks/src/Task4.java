import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Task4 {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEpdb1";
    private static final String USER = "hr";
    private static final String PASS = "1234";

    public static void main(String[] args) {
        String dropPhone = "DROP TABLE Phone";
        String dropEmployee = "DROP TABLE Employee";

        String createEmployee = "CREATE TABLE Employee (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100), " +
                "age NUMBER" +
                ")";

        String createPhone = "CREATE TABLE Phone (" +
                "id NUMBER PRIMARY KEY, " +
                "phoneNumber VARCHAR2(20), " +
                "employee_id NUMBER UNIQUE, " +
                "CONSTRAINT fk_phone_employee FOREIGN KEY (employee_id) REFERENCES Employee(id)" +
                ")";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            try {
                stmt.executeUpdate(dropPhone);
            } catch (SQLException ignored) {}

            try {
                stmt.executeUpdate(dropEmployee);
            } catch (SQLException ignored) {}

            stmt.executeUpdate(createEmployee);
            System.out.println("Employee table created.");

            stmt.executeUpdate(createPhone);
            System.out.println("Phone table created.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
