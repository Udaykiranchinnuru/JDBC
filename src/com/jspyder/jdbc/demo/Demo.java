package com.jspyder.jdbc.demo;

import javax.imageio.stream.ImageInputStream;
import java.sql.*;
import java.util.Scanner;

public class Demo {
    final static Scanner scn=new Scanner(System.in);
    static String dbUrl = "jdbc:mysql://localhost:3306/db2";
    static String username = "root";
    static String password1 = "Root@123";


    public static void adduser() {

        try {
            Connection connection=DriverManager.getConnection(dbUrl,username,password1);
            System.out.println("connection successful");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("unable to connect");
        }

    }

    public static void addUserv2() {

        System.out.println("enter a name");
        String name = scn.next();
        System.out.println("enter a mobile");
        String mobile = scn.next();
        System.out.println("enter a password");
        String password = scn.next();


        String insertsql = "insert into db2.users values(0,?,?,?)";


        try {
            Connection c1 = DriverManager.getConnection(dbUrl,username,password1);
            PreparedStatement ps = c1.prepareStatement(insertsql);
            ps.setString(1, name);
            ps.setString(2, mobile);
            ps.setString(3, password);

            int rowsaffected=ps.executeUpdate();
            System.out.println(rowsaffected+" rows added ...");

        } catch (SQLException e) {
            e.printStackTrace();
        }}
        public static void updateuser ()
        {

            String dbUrl="jdbc:mysql://localhost:3306/db2";
            String username="root";
            String password1="Root@123";
            System.out.println("enter the newmobile number");
            String newmobile=scn.next();
            System.out.println("enter the current mobile number");
            String currmobile=scn.next();
            String updatesql="update db2.users set mobile=? where mobile=?;";
            try {
                Connection connection=
                        DriverManager.getConnection(dbUrl,username,password1);
                System.out.println("database connnection successfull");
                PreparedStatement ps1=connection.prepareStatement(updatesql);
                ps1.setString(1,newmobile);
                ps1.setString(2,currmobile);

                ps1.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("unable to connect the database");
            }
        }

    public static void deleteUser() {

        System.out.println("Enter the mobile number to delete:");
        String mobile = scn.next();

        String deleteSql = "DELETE FROM users WHERE mobile = ?;";

        try {
            Connection connection = DriverManager.getConnection(dbUrl, username, password1);
            System.out.println("Database connection successful!");

            PreparedStatement ps = connection.prepareStatement(deleteSql);
            ps.setString(1, mobile);

            int rows = ps.executeUpdate();

            // print directly, no if-else
            System.out.println(rows +" Rows deleted ");

            connection.close();

        }
        catch (SQLException e)
        {
            System.out.println("Error while deleting user:");
            e.printStackTrace();
        }
    }
    public  static  void getUser()
    {
        String selectSql="select * from users";
        try {
            Connection connection=DriverManager.getConnection(dbUrl,username,password1);
            Statement stm1=connection.createStatement();
           ResultSet   rs = stm1.executeQuery(selectSql);
           boolean b1=rs.next();

            while(rs.next()==true)
            {
                int userid = rs.getInt("userid");
                String name = rs.getString("name");
                String mobile = rs.getString("mobile");
                String password = rs.getString("password");

                System.out.println(userid+" " +name+" " +mobile+" " +password+" ");
            }

        }

        catch (SQLException e)
        {
            e.printStackTrace();

        }
    }
    public static void getuserbymobile()
    {

        String selectsql="select * from users where mobile=?";

        try {
           Connection connection= DriverManager.getConnection(dbUrl,username,password1);
           PreparedStatement pstm=connection.prepareStatement(selectsql);
            System.out.println("enter user mobile to search");
            String mobile=scn.next();
            pstm.setString(1,mobile);
            ResultSet rs=pstm.executeQuery();

            if(rs.next()==true)
            {
                String name=rs.getString("name");
                System.out.println("mobile number found");
            }
            else
            {
                System.out.println("user not found next");
            }


        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) {
        System.out.println("program starts--");
        //adduser();
        //addUserv2();


    //updateuser();
     //deleteUser();
       // getUser();
        getuserbymobile();
        System.out.println("program ends--");
    }
}
