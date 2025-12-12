package hotel;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotelDB?useSSL=false&allowPublicKeyRetrieval=true",
                    "root",
                    "" // XAMPP default password is empty
            );

            System.out.println("Database Connected Successfully!"); // DEBUG

        } catch (Exception e) {
            System.out.println("Database Error: " + e);
        }
        return con;
    }
}
