package com.assignment.project1;

import java.util.Scanner;

public class UperCase {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
        
		//check Upper&Lower Case, Special char, Digit char 
		
		System.out.print("Character: ");
		char ch = sc.next().charAt(0);   

        if (ch >= 'A' && ch <= 'Z') 
         {
        	ch = (char)(ch + 32);
            System.out.println("Lowercase Alphabet: " + ch);
         }
        else if (ch >= 'a' && ch <= 'z') 
         {
        	ch = (char)(ch - 32);
            System.out.println("Uppercase Alphabet: "+ ch);
         }
        else if (ch >= '0' && ch <= '9') 
         {
        	int num = (ch - 0);
        	
    		if(num%2==0)
    		{
    			System.out.println("Number is Even");
    		
    		}
    		else 
    		{
    			System.out.println("Number is Odd");	
    		}
         }
        else
         {  
        	int ascii = (int)ch;   
            System.out.println("ASCII Value: " + ascii);
            
         }


		
		sc.close();

 }
	}



