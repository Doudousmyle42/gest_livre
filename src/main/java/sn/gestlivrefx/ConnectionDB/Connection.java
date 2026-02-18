package sn.gestlivrefx.ConnectionDB;

import java.sql.DriverManager;

public class Connection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/livre_db?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "doudou";

    public static java.sql.Connection getConnexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
