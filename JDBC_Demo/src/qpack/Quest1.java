package qpack;

import java.sql.*;

import pack.DBConnection;

public class Quest1 {
	public static void main(String[] args) throws Exception{
		DBConnection dbcon = new DBConnection();
		Connection con = dbcon.getDbConnection();
		if (con != null) {
			System.out.println("Conection Established");
		}
		 Statement stmt = con.createStatement();

         String query = "SELECT cid, cname "
                 + "FROM customers "
                 + "WHERE city='Mumbai' AND balance > 5000";

         ResultSet rs = stmt.executeQuery(query);

         while (rs.next()) {
             System.out.println(
                     rs.getInt(1) + " "
                     + rs.getString(2));
         }

         con.close();
		
	}

}
