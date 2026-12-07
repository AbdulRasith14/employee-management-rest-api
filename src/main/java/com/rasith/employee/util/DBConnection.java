package com.rasith.employee.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

        private static final String url = "jdbc:postgresql://localhost:5432/employee_db";
        private static final String username = "postgres";
        private static final String password = "Abdul14";


        public static Connection getConnection() throws SQLException {

                try {
                        Class.forName("org.postgresql.Driver");
                } catch (ClassNotFoundException e) {
                        throw new SQLException("PostgreSQL JDBC Driver not found!", e);
                }

                return DriverManager.getConnection(url, username, password);
        }

}
