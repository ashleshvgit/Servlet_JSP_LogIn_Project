package com.ashlesh.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertCredential {
	public static boolean register(String username,String password)
	{
		Connection con=ConnectionObject.getObject();
		try {
			String q="insert into userinfo values(?,?)";
			PreparedStatement pstn=con.prepareStatement(q);
			pstn.setString(1, username);
			pstn.setString(2, password);
			int row=pstn.executeUpdate();
			if(row>0)
				return true;
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			try {if(con!=null && !con.isClosed())
				con.close();}catch(Exception e) {e.printStackTrace();}
		}
		return false;
	}

}
