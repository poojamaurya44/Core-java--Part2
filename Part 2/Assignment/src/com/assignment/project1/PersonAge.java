package com.assignment.project1;

import java.util.Scanner;

public class PersonAge {
	
	public static void main(String[] args) 
	 {
		Scanner sc = new Scanner (System.in);
		
		System.out.print(" Name:");
		String name = sc.nextLine();
		
		System.out.print("Age:");
		int age = sc.nextInt();
		
		for(int a = 1; a<=age ; a++) 
		{ 
		   System.out.println (name );
		}
		
 }
}
