package com.ashlesh.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FetchCredential {
	public static boolean login(String username,String password)
	{
		Connection con=ConnectionObject.getObject();
		try
		{
		String q="select * from userinfo where name=? and password=?;";
		PreparedStatement pstn=con.prepareStatement(q);
		pstn.setString(1, username);
		pstn.setString(2, password);
		ResultSet rs=pstn.executeQuery();
		if(rs.next())
			return true;
		}catch(Exception e)
		{
			e.printStackTrace();
		}finally
		{
			try {if( con!=null && !con.isClosed())
				con.close();}catch(Exception e) {e.printStackTrace();}
		}
		return false;
	}

}
