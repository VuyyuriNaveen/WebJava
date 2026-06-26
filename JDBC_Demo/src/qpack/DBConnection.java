package qpack;


import java.sql.*;

public class DBConnection {

 public Connection getDbConnection() throws Exception{
  
  Class.forName("com.mysql.cj.jdbc.Driver");
  
  String dburl="jdbc:mysql://localhost:3306/mydb";
  String uname ="root";
  String pwd="cdac@123";
  
  Connection con = DriverManager.getConnection(dburl, uname, pwd);
  
  return con;
 }
	
}