package qpack;

import java.sql.*;

import pack.DBConnection;

public class Quest2 {
	
	public static void main(String[] args) throws Exception{
		DBConnection dbcon = new DBConnection();
		Connection con = dbcon.getDbConnection();
		if (con != null) {
			System.out.println("Conection Established");
		}
		 Statement stmt = con.createStatement();

         String query = "SELECT * FROM customers "
                 + "WHERE balance = "
                 + "(SELECT MAX(balance) FROM customers)";

         ResultSet rs = stmt.executeQuery(query);

         while (rs.next()) {
        	 			System.out.println(rs.getInt("cid") + " "
                     + rs.getString("cname") + " "
                     + rs.getString("city") + " "
                     + rs.getFloat("balance"));
         }

         con.close();
		
	}


}
