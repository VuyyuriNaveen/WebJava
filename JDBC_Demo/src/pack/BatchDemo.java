package pack;

import java.sql.*;

public class BatchDemo {

 public static void main(String[] args) throws Exception {
  
  DBConnection dbcon = new DBConnection();
  Connection con = dbcon.getDbConnection();
  
  if(con != null)
   System.out.println("Connection success");
  
  Statement st = con.createStatement();
  String iq = "insert into account(accBal, accType) values(45000,'Savings'),(34000,'Curent')";
  st.addBatch(iq);
  String uq = "update account set accType ='Current' where accNum = 1";
  st.addBatch(uq);
  String dq = "delete from account where accNum = 8";
  st.addBatch(dq);
  
  int[] x = st.executeBatch();
  
  ResultSet rs = st .executeQuery("select * from account");
  while(rs.next()) {
   System.out.println(rs.getInt(1)+" "+rs.getDouble(2)+" "+rs.getString(3));
  }
  
  con.close();
  
 }
}