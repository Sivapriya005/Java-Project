package com.MedicineProject;

import java.util.*;
import java.sql.*;
public class Userloginpage{

	static final  String  url="jdbc:mysql://localhost:3306/PROJECT";
	static final String username="root";
	static final String pass="your_password";

	public static void main(String[] args) {
		
		try(Connection con=DriverManager.getConnection(url,username,pass)){
			Scanner in=new Scanner(System.in);
			while(true) {
				System.out.println("-------------------------------");
				System.out.println("Medicine Expiry Alert System");
				System.out.println("------------------------------");
				System.out.println("1.user registration");
				System.out.println("2.user login");
				System.out.println("-----------------");
				System.out.println("enter your choice");
				int choice=in.nextInt();

				switch(choice) {
				case 1:
					System.out.println("User Registration");
					System.out.println("-------------------------");
					System.out.println("enter user_id ");
					int user_id=in.nextInt();
					in.nextLine();		
					System.out.println("enter  user_name :");
					String name=in.nextLine();
				
					System.out.println("enter password : ");
					String password=in.nextLine();
					System.out.println("enter  user_type (home,hospital,medical)");
					String user_type=in.nextLine();
				                 
					
					String insertque="insert into User_log(user_id,user_name,password,user_type) values(?,?,?,?)";
					try(PreparedStatement stm=con.prepareStatement(insertque)){
						stm.setInt(1, user_id);
						stm.setString(2,name);
						stm.setString(3,password);
						stm.setString(4, user_type);  
					
					int rs=stm.executeUpdate();
					
					if(rs > 0) {
						System.out.println("user details added successfully...");
						if(user_type.equalsIgnoreCase("medical") ||user_type.equalsIgnoreCase("hospital")) {
					        Organizationdashboard.organization(user_id,user_type);
						 }
					}
					
					else {
						System.out.println("check the details ..the details are not correct");
					}
					}	
					break;
				
			case 2:
			     
				System.out.println("user login");
				System.out.println("---------------------");
				in.nextLine();
				System.out.println("enter user_name");
				String name1=in.nextLine();
				System.out.println("enter password");
				String pass=in.nextLine();
				System.out.println("enter user_type");
				String user_type1=in.nextLine();
				
				String selecque="select * from  user_log  where user_name=? and password=? and user_type=?";
				try(PreparedStatement stm=con.prepareStatement(selecque)){
				
					stm.setString(1,name1);
					stm.setString(2,pass);
					stm.setString(3, user_type1);
					try( ResultSet rs=stm.executeQuery()){
						if (rs.next()) {
						    System.out.println("login success");
						    System.out.println(" ");
						    System.out.println("welcome " + name1);
						    int user_id1 = rs.getInt("user_id");
						    String userType = rs.getString("user_type");
					        UserDashboard.openDashboard(user_id1, userType);
						}
					
					else {
						System.out.println("invalid user_name or password");
					}
					}
				}
			   
				break;	
			}		
			
			
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}


}
