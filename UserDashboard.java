package com.MedicineProject;

public class UserDashboard {

	
		public  static void openDashboard(int User_id,String user_type) {
			
			 if(user_type.equalsIgnoreCase("Home")) {
				
				 HomeDashboard.showDashboard(User_id);
			 }
				
			 else if(user_type.equalsIgnoreCase("Hospital")){
				
				 HospitalDashboard.showDashboard(User_id);
			 }
			 else if(user_type.equalsIgnoreCase("Medical")) {
				
				 MedicalDashboard.showDashboard(User_id);
			 }
			 else {
				 System.out.println("invalid user type..please check it");
			 }
			}

}
