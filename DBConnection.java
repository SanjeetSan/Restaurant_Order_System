package com.restaurant.util;

import java.sql.*;

public class DBConnection {
	private static final String url = "jdbc:mysql://localhost:3306/restaurantdb";
	private static final String user = "root";
	private static final String pass = "sanjeet";
	
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url,user,pass);
			System.out.println("DB Connection Successful!");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
