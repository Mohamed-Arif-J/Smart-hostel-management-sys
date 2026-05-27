package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url =
    "jdbc:mysql://mysql-smarthostelsys-smarthosteldatabase.h.aivencloud.com:11514/smart_hostel?ssl-mode=REQUIRED";

    static String username = "avnadmin";

    static String password = System.getenv("DB_PASSWORD");
    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                url,
                username,
                password
        );
    }

    public static void main(String[] args) {

        try (Connection con = getConnection()) {

            System.out.println("Connected successfully!");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}