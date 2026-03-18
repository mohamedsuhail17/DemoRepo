/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author user
 */
public class Tables {
    
    private static boolean checkTableExists(Statement st, String tableName) throws Exception{
        ResultSet rs=st.executeQuery("SHOW TABLES LIKE '"+ tableName + "'");
        return rs.next();
    } 
    
    public static void main(String[] args){
        Connection con= null;
        Statement st=null;
        
        try{
            con = ConnectionProvider.getConnection();
            
            st =con.createStatement();
            
            if(!checkTableExists(st, "userdetails")){
                st.executeUpdate("CREATE TABLE userdetails (id INT AUTO_INCREMENT PRIMARY KEY,name VARCHAR(255) NOT NULL,gender VARCHAR(50)NOT NULL, rollnum VARCHAR(30) NOT NULL, class VARCHAR(50) NOT NULL, email VARCHAR(255) NOT NULL,contact VARCHAR(20) NOT NULL,address VARCHAR(500),uniqueregid VARCHAR(100) NOT NULL, imagename VARCHAR(100));");
            }
            if(!checkTableExists(st, "userattendance")){
                st.executeUpdate("CREATE TABLE userattendance (userid INT NOT NULL, date DATE NOT NULL,checkin DATETIME,checkout DATETIME,workduration VARCHAR(100));");
            }
            
            JOptionPane.showMessageDialog(null, "Tables Checked/Created Successfully");
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }finally{
            try {
                if(con != null){
                    con.close();
                }
                if(st !=null){
                    st.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
