
package EmployeeManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_db";

    private static final String USERNAME = "root";

    public static Connection getConnection() {

        String password = System.getenv("DB_PASSWORD");

        try {
            Connection con = DriverManager.getConnection(
                    URL, USERNAME, password
            );

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
