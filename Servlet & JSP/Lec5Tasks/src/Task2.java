import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Task2 {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEpdb1";
    private static final String USER = "hr";
    private static final String PASS = "1234";

    public static void main(String[] args) {
        String dropLink = "DROP TABLE Doctor_Patient";
        String dropDoctor = "DROP TABLE Doctor";
        String dropPatient = "DROP TABLE Patient";

        String createDoctor = "CREATE TABLE Doctor (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100), " +
                "salary NUMBER" +
                ")";

        String createPatient = "CREATE TABLE Patient (" +
                "id NUMBER PRIMARY KEY, " +
                "name VARCHAR2(100), " +
                "age NUMBER" +
                ")";

        String createDoctorPatient = "CREATE TABLE Doctor_Patient (" +
                "doctor_id NUMBER NOT NULL, " +
                "patient_id NUMBER NOT NULL, " +
                "CONSTRAINT pk_doctor_patient PRIMARY KEY (doctor_id, patient_id), " +
                "CONSTRAINT fk_dp_doctor FOREIGN KEY (doctor_id) REFERENCES Doctor(id), " +
                "CONSTRAINT fk_dp_patient FOREIGN KEY (patient_id) REFERENCES Patient(id)" +
                ")";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            try {
                stmt.executeUpdate(dropLink);
            } catch (SQLException ignored) {}

            try {
                stmt.executeUpdate(dropDoctor);
            } catch (SQLException ignored) {}

            try {
                stmt.executeUpdate(dropPatient);
            } catch (SQLException ignored) {}

            stmt.executeUpdate(createDoctor);
            System.out.println("Doctor table created.");

            stmt.executeUpdate(createPatient);
            System.out.println("Patient table created.");

            stmt.executeUpdate(createDoctorPatient);
            System.out.println("Doctor_Patient table created.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
