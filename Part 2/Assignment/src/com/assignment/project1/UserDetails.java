package com.assignment.project1;

import java.util.Scanner;

public class UserDetails {
	
	public static void main(String[] args) 
	 {
		
		Scanner sc = new Scanner (System.in);
		
		//User Details
		
		System.out.print("User Name:");
		String user_name = sc.nextLine();
	    
		
	    System.out.print("User ID :");
	    int user_id = sc.nextInt();
	    
	    System.out.print("User Phone NO. :");
       long user_phone_no = sc.nextLong();
       
       System.out.print("Email ID:");
       String email_id = sc.next();
       
       System.out.print("Gender M/F :");
       char gender = sc.next().charAt(0);
       
       System.out.print("hight:");
       float height = sc.nextFloat(); 
       
       System.out.print("User Age:");
       byte user_age = sc.nextByte();
       
       System.out.print("Salary:");
       double salary = sc.nextDouble();
       
       System.out.print("Address:");
       sc.nextLine();
       String address = sc.nextLine();
       
       System.out.print("User login True/False:");
       boolean user_logged_in = sc.nextBoolean();
       
       System.out.print("Joining year:");
       short joining_year = sc.nextShort();
       
       System.out.print("Is active True/False:");
       boolean is_active = sc.nextBoolean();
       
       System.out.print("Department Name: ");
       String department = sc.next();
       
       
       System.out.print("Experience: ");
       int experience = sc.nextInt();

       
       System.out.print("Marital Status S/M : ");
       char marital_status = sc.next().charAt(0);

       
       System.out.print("Bonus Percentage: ");
       float bonus = sc.nextFloat();
       
       
       System.out.println("\n--- User Details ---");
       System.out.println("Name: " + user_name);
       System.out.println("ID: " + user_id);
       System.out.println("Phone: " + user_phone_no);
       System.out.println("Email: " + email_id);
       System.out.println("Gender: " + gender);
       System.out.println("Height: " + height);
       System.out.println("Age: " + user_age);
       System.out.println("Salary: " + salary);
       System.out.println("Address:" + address);
       System.out.println("Logged In: " + user_logged_in);
       System.out.println("Joining Year: " + joining_year);
       System.out.println("Active: " + is_active);
       System.out.println("Department: " + department);
       System.out.println("Experience: " + experience);
       System.out.println("Marital Status: " + marital_status);
       System.out.println("Bonus: " + bonus+"%");
       
      sc.close();
      
      
	}

}


