import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Task1 {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEpdb1";
    private static final String USER = "hr";
    private static final String PASS = "1234";

    public static void main(String[] args) {
        String dropPlayer = "DROP TABLE Player";
        String createPlayer = "CREATE TABLE Player (" +
                "id NUMBER NOT NULL UNIQUE, " +
                "name VARCHAR2(100) UNIQUE, " +
                "age NUMBER" +
                ")";

        String dropManger = "DROP TABLE Manger";
        String createManger1 = "CREATE TABLE Manger (" +
                "id NUMBER NOT NULL, " +
                "name VARCHAR2(100), " +
                "salary NUMBER, " +
                "CONSTRAINT uq_manger_id_name UNIQUE (id, name)" +
                ")";

        String createManger2 = "CREATE TABLE Manger (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100), " +
                "age NUMBER" +
                ")";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            try {
                stmt.executeUpdate(dropPlayer);
            } catch (SQLException ignored) {}
            stmt.executeUpdate(createPlayer);
            System.out.println("Player table created.");

            try {
                stmt.executeUpdate(dropManger);
            } catch (SQLException ignored) {}
            stmt.executeUpdate(createManger1);
            System.out.println("Manger (salary + composite unique) created.");

            stmt.executeUpdate(dropManger);
            stmt.executeUpdate(createManger2);
            System.out.println("Manger (age + primary key) created.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
