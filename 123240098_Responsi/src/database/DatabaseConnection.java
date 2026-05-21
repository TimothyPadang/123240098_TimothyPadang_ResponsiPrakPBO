/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lab Informatika
 */
public class DatabaseConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private static Connection connection = null;
	
	private DatabaseConnection() {}
	
	public static Connection getConnection() throws  SQLException{
		if (connection == null || connection.isClosed()) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				connection = DriverManager.getConnection(URL, USER, PASSWORD);
				System.out.println("Koneksi Database berhasil");
			} catch (ClassNotFoundException e) {
				throw new SQLException("MYSQL JDBC Driver tidak ditemukan: " + e.getMessage());
			}
			
		}
	return connection;
	
	}
	
	public static void closeConnection(){
		if (connection != null) {
			try {
				connection.close();
				System.out.println("Koneksi database ditutup");
			} catch (SQLException e) {
				System.out.println("ERROR menutup koneksi:" + e.getMessage());
			}
			
		}
	
	}
}
