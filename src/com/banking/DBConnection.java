package com.banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            String driver = "com.mysql.cj.jdbc.Driver";

            String url = "jdbc:mysql://localhost:3306/bank";

            String user = "ajeer";

            String pass = "ajeer9550";

            Class.forName(driver);

            con = DriverManager.getConnection(url, user, pass);

            System.out.println("Connection Successful!");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}