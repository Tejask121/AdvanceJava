package My_Package;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/emp_db",
                "root",
                "Jack@121xz"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}