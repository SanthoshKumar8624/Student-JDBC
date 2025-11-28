import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded!");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Students",
                    "root",
                    "8624"
            );

            System.out.println("Connected to DB!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
