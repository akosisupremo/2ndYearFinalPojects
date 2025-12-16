package dao;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class BaseDAO {
	    private static final String URL = "jdbc:mysql://localhost:3306/schoolbilling_db";
	    private static final String USER = "root"; 
	    private static final String PASSWORD = ""; 

	    public static Connection getConnection() {
	        Connection conn = null;
	        try {
	            conn = DriverManager.getConnection(URL, USER, PASSWORD);
	        } catch (Exception e) {
	            System.out.println("❌ Database connection failed: " + e.getMessage());
	        }
	        return conn;
	    }
}
