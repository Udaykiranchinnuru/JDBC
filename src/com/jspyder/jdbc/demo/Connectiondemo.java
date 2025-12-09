package com.jspyder.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.sql.DriverManager.getConnection;

public class Connectiondemo {
    public static void main(String[] args) {
        System.out.println("ps");

        String dburl= "jdbc:mysql://localhost:3306/newdatabas1";
        String username="root";
        String password="Root@123";
        try {
            Connection connection= DriverManager.getConnection(dburl,username,password);
            System.out.println(" database connection succesfull");
        } catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println(" unnable to connect to database");
        }

        System.out.println("program starts... dinga ");
        }


    }

