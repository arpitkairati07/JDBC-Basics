package com.arpit.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AccountDAO {
	public static void main(String[] args) {
		try (
			    Connection connection = DriverManager.getConnection(
			        "jdbc:mysql://localhost/mydb", "root", "arpit");
			    Statement statement = connection.createStatement();
			    ResultSet rs = statement.executeQuery("select * from account");
			) {
			    while (rs.next()) {
			        System.out.println("Account Number is : " + rs.getString(1));
			        System.out.println("First Name is : " + rs.getString(3));
			        System.out.println("Last Name is : " + rs.getString(2));
			        System.out.println("Active Balance is : " + rs.getString(4));
			        System.out.println("*******************************************************");
			    }
			} catch (SQLException e) {
			    e.printStackTrace();
			}
}
	}
