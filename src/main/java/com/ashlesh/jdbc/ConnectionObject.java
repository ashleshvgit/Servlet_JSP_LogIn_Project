package com.ashlesh.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionObject {
	public static Connection getObject() {
		String url="jdbc:mysql://localhost:3306/servelt_project_db";
		String user="root";
		String password="test";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url, user, password);
			if(con!=null)
				return con;
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

}
