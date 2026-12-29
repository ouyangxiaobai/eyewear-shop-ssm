package com.util;

import java.sql.*;

public class DBManager {
	static String driver = "com.mysql.cj.jdbc.Driver";

	static String url = "jdbc:mysql://localhost:3306/glasses?characterEncoding=utf-8";

	static String user = System.getenv("DB_USERNAME");

	static String pwd = System.getenv("DB_PASSWORD");

	static Connection con;

	public static Connection getCon() {
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, user, pwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public static void closeCon(Connection con) {
		try {
			if (con != null || !con.isClosed()) {
				con.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
