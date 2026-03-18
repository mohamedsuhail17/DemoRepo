/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.sql.*;
/**
 *
 * @author user
 */
public class ConnectionProvider {
    
    private static final String DB_NAME = "attendance_jframe_db";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "rifqa";
    
    public static Connection getConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL+"?useSSL = false",DB_USERNAME, DB_PASSWORD);
            
            if(!checkDatabaseExists(con, DB_NAME)){
                createDatabase(con, DB_NAME);
            }
            
            con=DriverManager.getConnection(DB_URL+DB_NAME+"?useSSL = false",DB_USERNAME, DB_PASSWORD);
            
            return con;
            
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    private static boolean checkDatabaseExists(Connection con, String dbName) throws Exception{
        Statement st= con.createStatement();
        return st.executeQuery("SHOW DATABASES LIKE '"+ dbName+ "'").next();
    }
    
    private static void createDatabase(Connection con, String dbName) throws Exception{
        Statement st=con.createStatement();
        st.executeUpdate("CREATE DATABASE "+ dbName);
        System.out.println("Database "+dbName+" created successfully.");
    }
}
