package com.sks;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnectivity {
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		Connection con = null;
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/saras_db", "root", "Kolkata12345");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		Statement stmt = null;
		
		try {
			stmt = con.createStatement();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		String query = "select * from car";
		
		ResultSet rs = null;
		try {
			 rs = stmt.executeQuery(query);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		try {
			while(rs.next()) {
				System.out.println("Company   : " + rs.getString("name"));
				System.out.println("Model     : " + rs.getString("model"));
				System.out.println("Make Year : " + rs.getString("make_year"));
				System.out.println("Price     : " + rs.getDouble("price"));
				System.out.println("_____________________________________");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		try {
			rs.close();
			stmt.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
