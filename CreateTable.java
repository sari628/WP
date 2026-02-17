package TA;

import java.sql.*;

public class CreateTable {

    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/user_management",
                "root",
                "Saritha@2003"
            );

            // Create Statement
            Statement stmt = con.createStatement();

            // SQL to create table
            String sql = "CREATE TABLE IF NOT EXISTS users (" +
                         "user_id INT PRIMARY KEY, " +
                         "name VARCHAR(50), " +
                         "email VARCHAR(60), " +
                         "status VARCHAR(20), " +
                         "joining_date DATE)";

            // Execute
            stmt.executeUpdate(sql);

            System.out.println("Users table created successfully!");
            
            String query = "INSERT INTO users (user_id, name, email, status, joining_date) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 10);
            ps.setString(2, "Santhosh");
            ps.setString(3, "santhosh@gmail.com");
            ps.setString(4, "Active");
            ps.setDate(5, Date.valueOf("2026-02-09"));

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println(" Data Inserted Successfully");
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
        }
    }
        
  
    



