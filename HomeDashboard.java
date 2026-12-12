package com.MedicineProject;

import java.util.*;
import java.sql.*;
import java.time.LocalDate;
import java.math.BigDecimal;

public class HomeDashboard {
	static final  String  url="jdbc:mysql://localhost:3306/PROJECT";
	static final String username="root";
	static final String pass="your_password";

			public static void showDashboard(int user_id) {
				System.out.println("-----------------");
				System.out.println("  Home Dashboard ");
				System.out.println("--------------------");
			
				try(Connection con=DriverManager.getConnection(url,username,pass)){
				    ExpiryAlert.showHomeAlerts(con, user_id);
				    System.out.println();

				    Scanner in=new Scanner(System.in);
				
				while(true) {
				System.out.println(" a) Add Medicine Details"+
				                "\n b) View Medicine Details"+
						        "\n c) Update Medicine Dteails"+
				                "\n d) Delete Medicine Details"+
						        "\n e) View Expiry details"+
				                "\n f)exit");
				System.out.println("enter your choice");
				String choice=in.nextLine();
	        	
				
				switch(choice) {
				case "a":
					System.out.println("Add Medicine Details");
					System.out.println("---------------------");
					
				    System.out.println("ENTER NO OF MEDICINES TO ADD");
					int no=in.nextInt();
					in.nextLine();
					for(int i=1;i<=no;i++) {
					System.out.println("Enter Medicine ID:");
					 int medicineId = in.nextInt();
					in.nextLine();
				    System.out.println("Enter Medicine Name:");
				    String medicineName = in.nextLine();

				    System.out.println("Enter Category:");
				    String category = in.nextLine();
				    System.out.println("Enter Purchase Date (yyyy-MM-dd):");
				       String date = in.nextLine();
				       LocalDate purchaseDate = LocalDate.parse(date);
				       System.out.println("enter Manufacture Date (yyyy-mm-dd)");
				       String mDate=in.nextLine();
				       LocalDate mDate1=LocalDate.parse(mDate);
				       System.out.println("enter Expiry Date (yyyy-mm-dd)");
				       String Edate=in.nextLine();
				       LocalDate Edate1=LocalDate.parse(Edate);
					   System.out.println("enter Quantity of medicine");
					   int quantity=in.nextInt();
					   in.nextLine();

					String insertque="insert into Home_medicine(user_id,medicine_id,medicine_name,category,purchase_date,manufacture_date,expiry_date,quantity) values(?,?,?,?,?,?,?,?)";
					 try (PreparedStatement st = con.prepareStatement(insertque)) {
						 st.setInt(1,user_id);
						 st.setInt(2, medicineId);
					        st.setString(3, medicineName);
					        st.setString(4, category);
					        st.setString(5,date);
					        st.setString(6,mDate);
					        st.setString(7, Edate);
					        st.setInt(8, quantity);
					   int rows=st.executeUpdate();
					   if(rows>0) {
						   System.out.println(rows+" Added successfully");  
					   }
					   else {
						   System.out.println("invalid data entry");
					   }
					 }	
				}
					 break;
				
				case "b":
					System.out.println("View Medicine Details");
					System.out.println("-----------------------");
				
					String selectque ="Select * from Home_medicine where user_id=?";
					
					try(PreparedStatement st=con.prepareStatement(selectque)){
						st.setInt(1,user_id);
					
						try(ResultSet rs=st.executeQuery()){
						
						System.out.printf("%-12s %-18s %-25s %-25s %-25s %-25s %-25s %10s%n","user_id","medicine_id","medicine_name","category","purchase_date","manufacture_date","expiry_date","quantity");

						    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

						    while (rs.next()) {

						        System.out.printf("%-12d %-18d %-25s %-25s %-25s %-25s %-25s %10d%n",rs.getInt("user_id"),rs.getInt("medicine_id"),rs.getString("medicine_name"), rs.getString("category"),rs.getDate("purchase_date"), rs.getDate("manufacture_date"),rs.getDate("expiry_date"),rs.getInt("quantity"));
						    }
					}
					}
				
					break;
					
				case "c":
					System.out.println("Update medicine details");
					System.out.println("------------------------");
					System.out.println("enter your update option ");
					System.out.println("1.mendicine name "+"\n2.quantity ");
				    int option=in.nextInt();
				    in.nextLine();
		         switch(option) {
		         //update by column//
				        case 1:
							System.out.println("enter medicine name");
							String mname=in.nextLine();
							System.out.println("enter medicine id");
							int medicineid=in.nextInt();
							in.nextLine();
							 String upque="update Home_medicine set medicine_name=? where medicine_id=? and user_id=? ";
							 try(PreparedStatement st=con.prepareStatement(upque)){
								 st.setString(1,mname);
								 st.setInt(2,medicineid);
								 st.setInt(3, user_id);
							  int rs=st.executeUpdate();
							  if(rs>0) {
								  System.out.println("update successfully..");
							  }
								 
							 }
							 break;
						case 2:
							System.out.println("enter Quantity");
							int quantity1=in.nextInt();
							System.out.println("enter medicine id");
							int id1=in.nextInt();
							in.nextLine();
							 String upque1="update Home_medicine set Quantity=? where medicine_id=? and user_id=?";
							 try(PreparedStatement st=con.prepareStatement(upque1)){
								 st.setInt(1, quantity1);
								 st.setInt(2, id1);
								 st.setInt(3, user_id);
							  int rs=st.executeUpdate();
							  if(rs>0) {
								  System.out.println("update successfully..");
							  }
								 
							 }
							 break;
					  }
		           break;
				case "d":
					System.out.println("Delete medicine details");
					System.out.println("-------------------------");
					System.out.println("enter the medicine id");
					int mid1=in.nextInt();
					in.nextLine();
					String deleteque="delete from Home_medicine where medicine_id=? and user_id=?";
					try(PreparedStatement st=con.prepareStatement(deleteque)){
						st.setInt(1, mid1);
						st.setInt(2, user_id);
					   int rs=st.executeUpdate();
					   if(rs>0) {
						   System.out.println(rs+" deleted successfully..");
					   }
					}
					break;
					
				case "e":

				    System.out.println("View Expiry Details");
				    System.out.println("--------------------");
		             
		             
		             String selectQue1 =
		            		    "SELECT medicine_id, medicine_name, expiry_date, quantity, " +
		            		    "CASE " +
		            		    "WHEN expiry_date < CURDATE() THEN 'Expired' " +
		            		    "WHEN expiry_date = CURDATE() THEN 'Expires Today' " +
		            		    "WHEN expiry_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY) THEN 'Near Expiry' " +
		            		    "ELSE 'Valid' " +
		            		    "END AS expiry_status " +
		            		    "FROM Home_medicine " +
		            		    "WHERE user_id = ? " +
		            		    "ORDER BY expiry_date";

				    try (PreparedStatement st = con.prepareStatement(selectQue1)){
				    	
				    st.setInt(1,user_id);
				        try( ResultSet rs = st.executeQuery()) {

				        System.out.printf("%-20s %-20s %-15s %-15s%n","Medicine ID","Medicine Name","Expiry Date","Expiry Status");
				        
				        System.out.println("--------------------------------------------------------------------------------");

				        while (rs.next()) {

				            System.out.printf("%-20d %-20s %-15s %-15s%n",rs.getInt("medicine_id"), rs.getString("medicine_name"),rs.getDate("expiry_date"),rs.getString("expiry_status"));
				            System.out.println("-----------------------------------------------------------------------------------");
				        }
				    }
				    }
				    break;
				case "f":
					System.out.println("Thank you to vist..");
					
					System.exit(0);
					break;
					default:
						System.out.println("invalid selection please check..");
				}
					
				}
				}
				
				
			   catch(SQLException e) {
				  e.printStackTrace();
			   }
            }
         }


	


	
