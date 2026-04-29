/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.*;


public class DBConnection {
   Connection conn;
   public Statement stm;

     DBConnection() 
     {
        try {
            
                
               conn = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe" ,"HOSPITAL", "2005");
                stm = conn.createStatement();
              
        } catch (SQLException ex) {
          ex.getMessage();
          
           }
          }
}