package com.ola.user;
import java.util.Scanner;

public class User {

	public static void main(String[] args) 
	 {
		
		Scanner sc = new Scanner (System.in);
		
		//User Details
		
		System.out.println("User Name(String):");
		String user_name = sc.nextLine();
	    
	    System.out.println("User ID(int)");
	    int user_id = sc.nextInt();
	    
	    System.out.println("User Phone NO.(long)");
        long user_phone_no = sc.nextLong();
        
        System.out.println("Email ID(String)");
        String email_id = sc.next();
        
        System.out.println("Gender(char)");
        char gender = sc.next().charAt(0);
        
        System.out.println("hight(Float)");
        float hight = sc.nextFloat(); 
        
        System.out.println("User Age(Byte)");
        byte user_age = sc.nextByte();
        
        System.out.println("Salary(Double)");
        double salary = sc.nextDouble();
        
        System.out.println("User login(Boolean)");
        boolean user_logged_in = sc.nextBoolean();
        
        System.out.println("Joining year(Short)");
        short joining_year = sc.nextShort();
        
        System.out.println("Is active(Boolean)");
        boolean is_active = sc.nextBoolean();
        
       sc.close();
	}

}
