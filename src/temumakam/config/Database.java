/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temumakam.config;

/**
 *
 * @author ASUS
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL ="jdbc:postgresql://localhost:5432/db_kebunbinatang";
    private static final String USER = "postgres";
    private static final String PASS = "iqbomziz215";
    public static Connection getConnection() {
    try {
        return DriverManager.getConnection(URL, USER, PASS);
    } catch (SQLException e) {
    System.out.println("Koneksi gagal: " + e.getMessage());
    return null;
    }
   }}
