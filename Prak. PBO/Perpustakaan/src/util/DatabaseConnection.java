/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author HP
 */
public class DatabaseConnection {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "perpustakaan_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
        + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    
    private static DatabaseConnection instance;
    private Connection connection;
    
    private DatabaseConnection(){}
    
    public static synchronized DatabaseConnection getInstance(){
        if(instance == null){
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException {
        try {
            if(connection == null || connection.isClosed()){
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("[DB] koneksi berhasil: " + DATABASE);
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "MySql JDBC Driver tidak ditemukan.\n" +
                    "Pastikan mysql-connector-j-*.jar ada di classpath.\n" +
                    "Detail: " +e.getMessage()
            );
        }
        return connection;
    }
    
    public void closeConnection(){
        if (connection != null){
            try {
                connection.close();
                System.out.println("[DB] Koneksi ditutup");
            } catch (SQLException e){
                System.err.println("[DB] Gagal menutup koneksi: " + e.getMessage());
            }
        }
    }
    
    public static void initDatabase(){
        try (Connection conn = getInstance().getConnection();
             Statement stmt = conn.createStatement()){
            
            stmt.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS " + DATABASE + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"
            );
            stmt.executeUpdate("USE " + DATABASE);
            
            System.out.println("[DB] Database " + DATABASE + " siap.");
            
            Model.UserDAO.initTable();
            Model.ItemDAO.initTables();
            
        } catch (SQLException e) {
            throw new RuntimeException(
                "Gagal menginisialisasi database.\n\n" +
                "Pastikan:\n" +
                "1. MySQL Server sedang berjalan\n" +
                "2. Konfigurasi host/user/password di DatabaseConnection.java sudah benar\n" +
                "3. File mysql-connector-j-*.jar ada di folder lib/\n\n" +
                "Error: " + e.getMessage(), e
            );
        }
    }
}
