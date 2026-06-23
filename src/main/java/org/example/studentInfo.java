package org.example;

import java.sql.*;

public class studentInfo {
    private  Connection con ;
    private Statement st;

    public studentInfo(){
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentmg", "root", "root");
            st = con.createStatement();
            System.out.println("Database Connected...");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void insertdetails(student stu){
        try{
            String sql = "INSERT INTO studentdetails VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,stu.getId());
            ps.setString(2,stu.getName());
            ps.setInt(3,stu.getAge());
            ps.setString(4,stu.getCourse());
            ps.executeUpdate();
            System.out.println("INSERT SUCESSFULLY...");

        }catch (Exception e){
            e.printStackTrace();
        }
    }






}
