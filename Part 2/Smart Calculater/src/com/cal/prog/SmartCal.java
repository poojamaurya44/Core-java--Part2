package com.cal.prog;

import java.util.Scanner;

import com.addition.prog.Addition;
import com.subtraction.prog.Subtraction;
import com.multiplication.prog.Product;
import com.division.prog.Division;
import com.extra.prog.Extra;

public class SmartCal {
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner (System.in);
		
		Addition a = new Addition();
		Subtraction s = new Subtraction();
		Product m = new Product();
		Extra e = new Extra();
		
		System.out.println("Welcome to Smart Calculation");
		System.out.println("   Choose the option  ");
		System.out.println(" --------------------------- ");
		
		int choice;
		while (true) {
	    System.out.println(" --------------------------- ");
		System.out.println("Enter 1 for Addition");
		System.out.println("Enter 2 for Subtraction");
		System.out.println("Enter 3 for Multiplication");
		System.out.println("Enter 4 for Division");
		System.out.println("Enter 5 for Extra");
		System.out.println("Enter 6 for Exit");

		
	
		choice = sc.nextInt();
		
		switch (choice) { 
		
		case 1:
			
			System.out.println("Enter first number:");
			int num1 = sc.nextInt();
			
			System.out.println("Enter second number:");
			int num2 = sc.nextInt();

			System.out.println("Enter third number:");
			int num3 = sc.nextInt();
			
			System.out.println("Addition (2 Number):" + a.add(num1,num2));
			System.out.println("Addition (3 Number):" + a.add(num1,num2, num3));
			break;
			
		case 2:	
			System.out.println("Enter first number:");
            num1 = sc.nextInt();

            System.out.println("Enter second number:");
            num2 = sc.nextInt();
			
            System.out.println("Subtraction: "+s.sub(num1,num2));
			break;
		
		case 3:	
		
			System.out.println("Enter first number:");
            num1 = sc.nextInt();

            System.out.println("Enter second number:");
            num2 = sc.nextInt();

            System.out.println("Enter third number:");
            num3 = sc.nextInt();
		
            System.out.println("Multiplication (2 numbers):"+ Product.mul(num1, num2));
    		System.out.println("Multiplication (3 numbers):"+ m.mul(num1, num2, num3));
		    break;
		
		
		case 4:
            System.out.println("Enter first number:");
            num1 = sc.nextInt();

            System.out.println("Enter second number:");
            num2 = sc.nextInt();

            System.out.println("Division: " + Division.div(num1, num2));
            break;
		
		
		case 5:
            System.out.println("Enter a word:");
            String word = sc.next();

            System.out.println("Upper to Lower: " + e.upperToLower(word));
            System.out.println("Lower to Upper: " + e.lowerToUpper(word));

            System.out.println("Enter number for square and cube:");
            int num = sc.nextInt();

            System.out.println("Square: " + e.square(num));
            System.out.println("Cube: " + e.cube(num));
            break;
		  
		case 6:
            System.out.println("Exiting program...");
            sc.close();
            return;

        default:
            System.out.println("Invalid Choice");
        }

            
	
	}
	}
}

