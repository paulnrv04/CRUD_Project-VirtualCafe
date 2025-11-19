/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
 
public class DatabaseConnection {
    public static Connection connect(){
        String url= "jdbc:mysql://localhost:3306/it2a";
        String user= "root";
        String password = "PValena1101";
        
        try {
            return DriverManager.getConnection(url, user, password);
        } catch(SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
