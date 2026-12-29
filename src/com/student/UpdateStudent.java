package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateStudent {

    public static void main(String[] args) {

        String sql =
            "UPDATE students SET name = ?, marks = ? WHERE roll_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

        	ps.setString(1, "Pushpa");
        	ps.setDouble(2, 95.5);
        	ps.setInt(3, 101);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}