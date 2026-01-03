/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package AplikasiPenjualan;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.awt.HeadlessException;
import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */
public class ConnectionDb {
    static final String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    static final String url = "jdbc:mysql://localhost:3306/penjualan";
    static final String user = "root";
    static final String pass = "";
    static Connection conn;
    static Statement stat;
    static ResultSet rs;
    
    public static Connection connectDatabase() {
        try {
            Class.forName(jdbc_driver);
        } catch (ClassNotFoundException cnf) {
            
        } try {
            conn = (Connection) DriverManager.getConnection (url, user, pass);
            JOptionPane.showMessageDialog(null, "Koneksi database berhasil");
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Koneksi Databse Gagal");
        } catch (HeadlessException e) {
            
        }
        return conn;
    }
}
