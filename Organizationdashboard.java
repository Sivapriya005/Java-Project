package com.MedicineProject;

import java.sql.*;
import java.util.*;
	
public class Organizationdashboard {
	static final  String  url="jdbc:mysql://localhost:3306/PROJECT";
	static final String username="root";
	static final String pass="your_password";

	public static void organization(int user_id,String user_type) {
		try(Connection con=DriverManager.getConnection(url,username,pass)){
			Scanner in=new Scanner(System.in);
		

 System.out.println("Organization Details"); 
System.out.println("---------------------");
System.out.println("Enter organization id (using 'OID')");
String batchid=in.nextLine();
System.out.println("Enter organization name");
String batchno=in.nextLine();

System.out.println("Enter organization type ");
String type=in.nextLine();
System.out.println("enter address ");
String address=in.nextLine();
System.out.println("Enter user id");
int user_id1=in.nextInt();

String insertque="insert into organization_details values(?,?,?,?,?)";
try(PreparedStatement st=con.prepareStatement(insertque)){
	  st.setString(1, batchid);
	  st.setString(2, batchno);
	  st.setString(3, type);
	  st.setString(4, address);
	  st.setInt(5,user_id);
	 int row1=st.executeUpdate();
	 if(row1>0) {
		 System.out.println(row1+" added successfully..");
	           }	 
           }  
		}
	catch(SQLException e) {
				System.out.println(e);
			}
		}
}

