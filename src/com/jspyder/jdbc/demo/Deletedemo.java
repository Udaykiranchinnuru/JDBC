package com.jspyder.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Deletedemo
{
    public static void main(String[] args) {
        System.out.println("ps");
      String dburl = "jdbc:mysql://localhost:3306/db2";
        String username = "root";
        String password = "Root@123";

        String deletesql = "delete from users  where mobile='7032592615';";

        try {
            Connection c1 = DriverManager.getConnection(dburl, username, password);
            System.out.println("connected to users db successfully");

            Statement stm1 = c1.createStatement();
            int rowsaffected = stm1.executeUpdate(deletesql);
            System.out.println(rowsaffected + "rows deleted");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        System.out.println("pe");
    }
}
