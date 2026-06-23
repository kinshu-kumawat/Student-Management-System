package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        studentInfo studentinfo = new studentInfo();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student By ID");
            System.out.println("3. Update Student ");
            System.out.println("4. Delete Student Details");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Student Id:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Student Name:");
                    String name = sc.nextLine();

                    System.out.println("Student Age:");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Student Course:");
                    String course = sc.nextLine();

                    student stu = new student(id, name, age, course);

                    studentinfo.insertdetails(stu);

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    System.out.println("Enter Student ID:");
                    int searchId = sc.nextInt();

                    studentinfo.viewdetails(searchId);

                    break;

                case 3:
                    System.out.println("Update Student Details:");

                    System.out.println("Student Id:");
                    int id1 = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Student Name:");
                    String name1 = sc.nextLine();

                    System.out.println("Student Age:");
                    int age1 = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Student Course:");
                    String course1 = sc.nextLine();

                    student updatestu = new student(id1, name1, age1, course1);

                    studentinfo.updatestudent(updatestu);
                    break;

                case 4:
                    System.out.println("Delete Student Details.");
                    System.out.println("Enter ID:");
                    int deleteId = sc.nextInt();

                    studentinfo.deletestudent( deleteId);

                    break;

                case 5:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}