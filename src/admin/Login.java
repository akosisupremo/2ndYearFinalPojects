package admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DatabaseConnection;

public class Login {
  static  Scanner sc = new Scanner(System.in);

    public static boolean login() {
       System.out.println("=== ADMIN LOGIN REQUIRED ===");
       System.out.print("Enter username: ");
       String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try (Connection conn = DatabaseConnection.getConnection()) {
            // --- Step 1: Check if admin exists ---
            String checkSQL = "SELECT * FROM admin WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSQL);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                if (storedPassword.equals(password)) {
                    System.out.println("✅ Login successful!");
                    return true;
                } else {
                    System.out.println("❌ Invalid password. Please try again.");
                    return false;
                }
            } else {
             
                System.out.println("No account found for this username.");
                System.out.print("Would you like to register as a new admin? (yes/no): ");
                String response = sc.nextLine();

                if (response.equalsIgnoreCase("yes")) {
                    String insertSQL = "INSERT INTO admin (username, password) VALUES (?, ?)";
                    PreparedStatement insertresponce = conn.prepareStatement(insertSQL);
                    insertresponce.setString(1, username);
                    insertresponce.setString(2, password);
                  
                    insertresponce.executeUpdate();
                    System.out.println("✅ Account created successfully! You can now log in.");
                    return true;
                } else {
                    System.out.println("Returning to login...");
                    return false;
                }
            }

        } catch (Exception e) {
            System.out.println("⚠️ Database error: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean logout() {
        System.out.print("\nAre you sure you want to log out? (yes/no): ");
        String response = sc.nextLine();

        if (response.equalsIgnoreCase("yes")) {
           System.out.print("Logging out");
           
        	for (int i = 0; i < 3; i++) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.print(".");
            }

            System.out.println("You have been logged out.");
            login();
            return true;  
        }

        System.out.println("Logout cancelled.");
        return false; 
    }
}