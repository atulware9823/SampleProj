package mypackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student {
	
	public void createDb() {
		try {

			String url = "jdbc:mysql://localhost:3306/";
			String username = "root";
			String password = "root";

			Connection conn = DriverManager.getConnection(url, username, password);
			Statement stm = conn.createStatement();
//			System.out.println("Connected successfully");
			String query = "create database student";
			stm.execute(query);
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void createTable() {
		try {

			String url = "jdbc:mysql://localhost:3306/student";
			String username = "root";
			String password = "root";

			Connection conn = DriverManager.getConnection(url, username, password);
			Statement stm = conn.createStatement();
//			System.out.println("Connected successfully");
			String query = "create table studentdetails (sid int(3), sname varchar(20))";
			stm.executeUpdate(query);
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void addStudent() {
		try {

			String url = "jdbc:mysql://localhost:3306/student";
			String username = "root";
			String password = "root";

			Connection conn = DriverManager.getConnection(url, username, password);
			Statement stm = conn.createStatement();
			System.out.println("Connected successfully");
			String query = "insert into studentdetails values(2, \"Anil\")";
			stm.execute(query);
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
}
