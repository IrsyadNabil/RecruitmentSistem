package Dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL         = "jdbc:mysql://localhost:3306/recruit_db";
    private static final String USER        = "root";
    private static final String PASS        = ""; // sesuaikan password MySQL kamu

    public static Connection getConnection() throws Exception {
        Class.forName(JDBC_DRIVER);
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
