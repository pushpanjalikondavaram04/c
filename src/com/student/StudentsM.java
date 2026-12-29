package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentsM{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll number: ");
        int roll_number = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        String sql = "INSERT INTO students (roll_number, name, marks) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, roll_number);
            ps.setString(2, name);
            ps.setDouble(3, marks);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Inserted Successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}