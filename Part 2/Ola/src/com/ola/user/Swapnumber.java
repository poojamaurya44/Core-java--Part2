package com.ola.user;

import java.util.Scanner;

public class Swapnumber {

	public static void main(String[] args) {
		
     Scanner sc = new Scanner (System.in);
     
     //swap 2 Number using 3 variable
        
		System.out.println("Enter First number");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second number");
		int num2 = sc.nextInt();
		
		
		int temp;
		temp = num1;
		num1 = num2;
		num2 = temp;
		
		System.out.println("After the swapping");
		
		System.out.println(" First number:"+ num1);
		
		System.out.println("Second number:"+ num2);
		
		
		

		
		sc.close();
	}

}
