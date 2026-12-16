import java.sql.*;
import javax.swing.*;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class MySQLConnect {
     private static Connection connection = null;
     public static Connection getConnection(){
         if(connection == null){
             try{
                 String connectionString = "jdbc:mysql://localhost:3306/student101";
                 connection = DriverManager.getConnection(connectionString,"root","password");
                 
             }catch(Exception e){
                 e.printStackTrace();
                 JOptionPane.showMessageDialog(null,"Error onnecting database","error",JOptionPane.ERROR_MESSAGE);
             }
         }
         return connection;
     }
}
