/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
public class test {
    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=quangthangstore;encrypt=false";
        String user = "sa";
        String pass = "123456";

        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Kết nối thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
