package com.baticonnect.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionTest {
    public static void main(String[] args) {
        System.out.println("=== BATICONNECT Database Connection Status ===\n");
        
        // Test PostgreSQL connection
        testPostgreSQL();
        
        // Test MySQL connection  
        testMySQL();
    }
    
    private static void testPostgreSQL() {
        System.out.println("1. Testing PostgreSQL Connection:");
        System.out.println("   URL: jdbc:postgresql://localhost:5432/baticonnect_db");
        System.out.println("   User: postgres");
        
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/baticonnect_db", 
                "postgres", 
                "ghizlan1234"
            );
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("   ✓ Status: CONNECTED");
                System.out.println("   ✓ Database: " + conn.getCatalog());
                conn.close();
            }
        } catch (ClassNotFoundException e) {
            System.out.println("   ✗ Status: DRIVER NOT FOUND");
            System.out.println("   Error: PostgreSQL JDBC driver not available");
        } catch (SQLException e) {
            System.out.println("   ✗ Status: CONNECTION FAILED");
            System.out.println("   Error: " + e.getMessage());
            System.out.println("   Possible causes:");
            System.out.println("     - PostgreSQL server not running");
            System.out.println("     - Database 'baticonnect_db' doesn't exist");
            System.out.println("     - Wrong username/password");
            System.out.println("     - Port 5432 not accessible");
        }
        System.out.println();
    }
    
    private static void testMySQL() {
        System.out.println("2. Testing MySQL Connection:");
        System.out.println("   URL: jdbc:mysql://localhost:3306/baticonnect");
        System.out.println("   User: root");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/baticonnect", 
                "root", 
                ""
            );
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("   ✓ Status: CONNECTED");
                System.out.println("   ✓ Database: " + conn.getCatalog());
                conn.close();
            }
        } catch (ClassNotFoundException e) {
            System.out.println("   ✗ Status: DRIVER NOT FOUND");
            System.out.println("   Error: MySQL JDBC driver not available");
        } catch (SQLException e) {
            System.out.println("   ✗ Status: CONNECTION FAILED");
            System.out.println("   Error: " + e.getMessage());
            System.out.println("   Possible causes:");
            System.out.println("     - MySQL server not running");
            System.out.println("     - Database 'baticonnect' doesn't exist");
            System.out.println("     - Wrong username/password");
            System.out.println("     - Port 3306 not accessible");
        }
        System.out.println();
    }
}