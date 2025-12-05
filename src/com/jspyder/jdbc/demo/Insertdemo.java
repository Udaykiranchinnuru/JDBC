package com.jspyder.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insertdemo
{
    public static void main(String[] args) {
        System.out.println("ps");
        String dburl= "jdbc:mysql://localhost:3306/db2";
        String username="root";
        String password="Root@123";

        String insertSql="insert into users values('0','rahul','9121113934" +
                "','pass149');";

        try {
            Connection c1= DriverManager.getConnection(dburl,username,password);
            System.out.println("connected to users db successfully");

            Statement stm1=c1.createStatement();
            int rowsaffected=stm1.executeUpdate(insertSql);
            System.out.println(rowsaffected+"rows added or inserted");
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }

        System.out.println("pe");
    }
}
