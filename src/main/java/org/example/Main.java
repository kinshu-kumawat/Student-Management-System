package org.example;
import java.util.Scanner;

public  class Main{
    public static void main(String[]args){

        Scanner sc =new Scanner(System.in);
        studentInfo studentinfo = new studentInfo();

        System.out.println("Student Id:");
        int id =sc.nextInt();
        sc.nextLine();

        System.out.println("Student Name:");
        String name= sc.nextLine();

        System.out.println("Student Age:");
        int age= sc.nextInt();
        sc.nextLine();

        System.out.println("Student Course:");
        String course = sc.nextLine();

        student stu = new student(id,name,age,course);
        studentinfo.insertdetails(stu);
    }


}