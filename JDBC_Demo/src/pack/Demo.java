package pack;

import java.sql.*;
public class Demo {
	
	public static void main(String[] args) throws Exception {
		
		String url="Jdbc:mysql://localhost:3306/mydb";
		String user="root";
		String pwd="cdac@123";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,user,pwd);
		
		if(con!=null) {
			System.out.println("Success");
		}
		
		Statement st=con.createStatement();
		String q="select * from dept";
		ResultSet rs=st.executeQuery(q);
		while(rs.next()){
			System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3));
			
		}
		con.close();
	}
	

}
