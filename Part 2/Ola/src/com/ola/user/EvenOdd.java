package com.ola.user;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
        
		//Even or Odd
		
		System.out.println("Number(int)");
		int num = sc.nextInt();
	
		if(num%2==0)
		{
			System.out.println("Number is Even");
		
		}
		else 
		{
			System.out.println("Number is Odd");	
		}
		
		
		
		
		sc.close();
	}

}
