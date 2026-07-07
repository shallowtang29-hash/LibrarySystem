package dbConnect;

import com.mysql.cj.jdbc.Driver;

import java.sql.*;

public class DataConnect {
        private static final String URL = "jdbc:mysql://localhost:3306/library";
        private static final String USER = "root";
        private static final String PASSWORD = "12345";

        public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
