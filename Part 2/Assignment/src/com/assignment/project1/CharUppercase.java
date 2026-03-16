package com.assignment.project1;

import java.util.Scanner;

public class CharUppercase {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
        
		//check Upper&Lower Case, Special char, Digit char 
		
		System.out.print("Character: ");
		char ch = sc.next().charAt(0);   

        if (ch >= 'A' && ch <= 'Z') 
         {
            System.out.println("Uppercase Alphabet " + ch);
         }
        else if (ch >= 'a' && ch <= 'z') 
         {
            System.out.println("Lowercase Alphabet "+ ch);
         }
        else if (ch >= '0' && ch <= '9') 
         {
            System.out.println("Digit " + ch);
         }
        else
         {
            System.out.println("Special Character " + ch );
         }


		
		sc.close();

 }
	}
