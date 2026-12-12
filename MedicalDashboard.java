package com.MedicineProject;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class MedicalDashboard {
	
	static final  String  url="jdbc:mysql://localhost:3306/PROJECT";
	static final String username="root";
	static final String pass="your_password";
	public static  void showDashboard(int user_id) {
		try(Connection con=DriverManager.getConnection(url,username,pass)){
			ExpiryAlert.showOrganizationAlerts(con, user_id);
			Scanner in=new Scanner(System.in);
			while(true) {
		System.out.println(" Medical Dashboard ");
		System.out.println("--------------------");
		
			System.out.println(" a) Add Medicine Details"+
                             "\n b) Add medicine Batch details"+
			                "\n c) View Medicine Details"+
					        "\n d) Update Medicine Dteails"+
			                "\n e) Delete Medicine Details"+
					        "\n f) View Expiry details"+
			                "\n g)View Stock Details"+
			                "\n h)exit");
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

			    System.out.println("Enter Manufacture:");
			    String Manufacture = in.nextLine();


				String insertque="insert into medicine_details(medicine_id,medicine_name,category,manufacture,user_id) values(?,?,?,?,?)";
				 try (PreparedStatement st = con.prepareStatement(insertque)) {
					 st.setInt(1, medicineId);
				        st.setString(2, medicineName);
				        st.setString(3, category);
				        st.setString(4, Manufacture);
				        st.setInt(5, user_id);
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
			       System.out.println("Add Medicine Batch Details");
			       System.out.println("---------------------------");
			       
			       System.out.println("enter Batch id(USE THE CODE BID)");
			      String id=in.nextLine();
			       System.out.println("enter batch no (USE THE CODE BNO)");
			      String bno=in.nextLine();
			       
			       System.out.println("enter medicine id");
			       int mid=in.nextInt();
			       in.nextLine();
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
				   System.out.println("enter price of per Unit ");
				 BigDecimal price=in.nextBigDecimal();
				 in.nextLine();
				 
				 String insertMB="insert into medicine_batch values(?,?,?,?,?,?,?,?,?)";
				 try(PreparedStatement st1=con.prepareStatement(insertMB)){
					 st1.setString(1,id);
					 st1.setString(2,bno);
					 st1.setInt(3,user_id);
					 st1.setInt(4,mid);
					 st1.setString(5,date);
					 st1.setString(6,mDate);
					 st1.setString(7,Edate);
					 st1.setInt(8,quantity);
					 st1.setBigDecimal(9,price);
					  int rows=st1.executeUpdate();
					   if(rows>0) {
						   System.out.println(rows+" Added successfully");  
					   }
					   else {
						   System.out.println("invalid data entry");
					   }
				 }
				 break;
			case "c":
				System.out.println("View Medicine Details");
				System.out.println("-----------------------");

				String selectque =
					    "SELECT md.*, mb.batch_id, mb.batch_no, " +"mb.purchase_date, mb.manufacture_date, " +
					    "mb.expiry_date, mb.quantity, mb.price " + "FROM medicine_details AS md " +
					    "JOIN medicine_batch AS mb " +"ON md.medicine_id = mb.medicine_id " +
					    "WHERE md.user_id = ?";
				
				try(PreparedStatement st=con.prepareStatement(selectque)){
					st.setInt(1,user_id);
				
					try(ResultSet rs=st.executeQuery()){
					
					System.out.printf("%-12s %-18s %-15s %-15s %-10s %-12s %-12s %-15s %-18s %-15s %-10s %-10s%n","medicine_id","medicine_name","category", "Manufacture","user_id","batch_id","batch_no","purchase_date","manufacture_date","expiry_date","quantity", "price" );

					    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

					    while (rs.next()) {

					        System.out.printf("%-12d %-18s %-15s %-15s %-10d %-12s %-12s %-15s %-18s %-15s %-10d %-10s%n",rs.getInt("medicine_id"),rs.getString("medicine_name"), rs.getString("category"),rs.getString("manufacture"),rs.getInt("user_id"),rs.getString("batch_id"), rs.getString("batch_no"),rs.getDate("purchase_date"), rs.getDate("manufacture_date"),rs.getDate("expiry_date"),rs.getInt("quantity"),rs.getBigDecimal("price"));
					    }
				}
				}
			
				break;
				
			case "d":
				System.out.println("Update medicine details");
				System.out.println("------------------------");
				System.out.println("enter your update option ");
				System.out.println("1.mendicine name "+"\n2.quantity "+"\n3.price");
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
						 String upque="update medicine_details set medicine_name=? where medicine_id=? and user_id=?";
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
						in.nextLine();
						System.out.println("enter medicine id");
						int id1=in.nextInt();
						in.nextLine();
						 String upque1="update medicine_batch set Quantity=? where medicine_id=? and user_id=? ";
						 try(PreparedStatement st=con.prepareStatement(upque1)){
							 st.setInt(1,quantity1);
							 st.setInt(2,id1);
							 st.setInt(3, user_id);
						  int rs=st.executeUpdate();
						  if(rs>0) {
							  System.out.println("update successfully..");
						  }
							 
						 }
						 break;
					case 3:
						System.out.println("enter price");
						 BigDecimal price1=in.nextBigDecimal();
						 in.nextLine();
						System.out.println("enter medicine id");
						int id2=in.nextInt();
						in.nextLine();
						 String upque2="update medicine_batch set price=? where medicine_id=? and user_id=?";
						 try(PreparedStatement st=con.prepareStatement(upque2)){
							 st.setBigDecimal(1, price1);
							 st.setInt(2,id2);
							 st.setInt(3, user_id);
						  int rs=st.executeUpdate();
						  if(rs>0) {
							  System.out.println("update successfully..");
						  }
						 }
						 break;
				  }
	           break;
			case "e":
				System.out.println("Delete medicine details");
				System.out.println("-------------------------");
				System.out.println("enter the medicine id");
				int mid1=in.nextInt();
				in.nextLine();
				String deleteque="delete from medicine_details where medicine_id=? and user_id=?";
				try(PreparedStatement st=con.prepareStatement(deleteque)){
					st.setInt(1, mid1);
					st.setInt(2, user_id);
				   int rs=st.executeUpdate();
				   if(rs>0) {
					   System.out.println(rs+" deleted successfully..");
				   }
				}
				break;
				
			case "f":

			    System.out.println("View Expiry Details");
			    System.out.println("--------------------");
	         
			    String selectQue1 =
			        "SELECT md.medicine_name, md.medicine_id, mb.batch_no, mb.expiry_date, " +
			        "CASE " +
			        "WHEN mb.expiry_date < CURDATE() THEN 'Expired' " +
			        "WHEN mb.expiry_date = CURDATE() THEN 'Expires Today' " +
			        "WHEN mb.expiry_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY) THEN 'Near Expiry' " +
			        "ELSE 'Valid' " +
			        "END AS expiry_status " +
			        "FROM medicine_details md " +
			        "JOIN medicine_batch mb " +
			        "ON md.medicine_id = mb.medicine_id "+"WHERE md.user_id = ? " +
			        "ORDER BY mb.expiry_date" ;

			    try (PreparedStatement st = con.prepareStatement(selectQue1)){
			    	
			    st.setInt(1,user_id);
			        try( ResultSet rs = st.executeQuery()) {

			        System.out.printf("%-20s %-15s %-15s %-15s %-15s%n","Medicine Name","Medicine ID","Batch No","Expiry Date","Expiry Status");
			        
			        System.out.println("--------------------------------------------------------------------------------");

			        while (rs.next()) {

			            System.out.printf("%-20s %-15d %-15s %-15s %-15s%n", rs.getString("medicine_name"),rs.getInt("medicine_id"), rs.getString("batch_no"),rs.getDate("expiry_date"),rs.getString("expiry_status"));
			        }
			    }
			    }
			    break;
			case "g":
				System.out.println("View Stock details");
				System.out.println("-------------------");
				String selectquery1 =
					    "SELECT md.medicine_id, md.medicine_name, mb.quantity, " +
					    "CASE " +
					    "WHEN mb.quantity <= 100 THEN 'Low Stock' " +
					    "WHEN mb.quantity <= 700 THEN 'Medium Stock' " +
					    "ELSE 'High Stock' " +
					    "END AS Stock_Status " +
					    "FROM medicine_details AS md " +
					    "JOIN medicine_batch AS mb " +
					    "ON md.medicine_id = mb.medicine_id " +
					    "WHERE md.user_id = ?";
				try(PreparedStatement st=con.prepareStatement(selectquery1)){
					st.setInt(1, user_id);
					try(ResultSet rs=st.executeQuery()){
						System.out.printf("%-10s %-20s %-15s %-15s%n","medicine_id","medicine_name","Quantity","Stock_Status");
					    System.out.println("----------------------------------------------------------");
					    
					    while(rs.next()) {
					    	System.out.printf("%-10d %-20s %-15d %-15s%n",rs.getInt("medicine_id"),rs.getString("Medicine_name"),rs.getInt("quantity"),rs.getString("Stock_status"));
					    }
					}
				
				}
					break;
					
			case "h":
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

