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

    public void viewdetails(int id){
        try{
            String sql ="SELECT * FROM studentdetails WHERE stu_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);

            ResultSet rs =ps.executeQuery();

            if(rs.next()){
                System.out.println("Student ID: " + rs.getInt("stu_id"));
                System.out.println("Student Name: " + rs.getString("stu_name"));
                System.out.println("Student Age: " + rs.getInt("stu_age"));
                System.out.println("Student Course: " + rs.getString("stu_course"));
            }else{
                System.out.println("Student not found!");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updatestudent(student stu){
        try{
            String sql= "UPDATE studentdetails SET stu_name=?, stu_age=?, stu_course=? WHERE stu_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, stu.getName());
            ps.setInt(2, stu.getAge());
            ps.setString(3, stu.getCourse());
            ps.setInt(4, stu.getId());

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Updated Successfully...");
            }else{
                System.out.println("Student ID not found!");
            }
        }catch(Exception e){
            e.printStackTrace();
        }

    }

    public void deletestudent(int deleteid){
        try{
            String sql = "DELETE FROM studentdetails WHERE stu_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,deleteid);
            ps.executeUpdate();

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Student ID not found!");
            }else{
                System.out.println("Student Deleted Successfully!");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }





}
