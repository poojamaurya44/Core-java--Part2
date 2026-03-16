package com.assignment.project1;

import java.util.Scanner;

public class ATM {
	
	static int balance = 50000;

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to Gurugram Bank ATM");
		System.out.println("   Please Insert your card  ");
		System.out.println(" --------------------------- ");
		
		while(true)
		{
		
		System.out.println("Please Select Transaction Type");
		System.out.println("     ");
		System.out.println("Enter 1 for Withdraw Cash");
		System.out.println("Enter 2 for Deposit Cash");
		System.out.println("Enter 3 for Balance Enquiry");
		System.out.println("Enter 4 for Exit");
		
		
		int cash = sc.nextInt();
		
		switch (cash) {
		
		case 1:
			 System.out.println("Enter Withdraw Amount");
			 withdraw(sc);
			 break;
		 
		case 2:
			 System.out.println("Enter Deposit Amount");
			 deposit(sc);
			 break; 
		     
		case 3:
			 System.out.println("Balance Enquiry");
			 System.out.println("Your Current Balance is:" + balance );
			 System.out.println("    ");
			 break;     
		
		case 4:
			 System.out.println("Thank you for using ATM");
		     return;
		     
		default:
            System.out.println("Invalid Number");
		     
		}
	 }
	}
   public static void  withdraw(Scanner sc) 
    {
	   while (true)
	   {
		  int money = sc.nextInt();
		  
		  if(money <= 0)
		  {
			  System.out.println("Invalid Ammount.Try Again.");
			  
		  }
		  
		  else 
		  {
		    if (money>0)
		    {
		    	
			  System.out.println ("you have entered:  " + money);
			 
			  System.out.println ("Press 1 to confirm");
			  System.out.println ("Press 2 to cancle");
		    }
		   
		  
		  int verify = sc.nextInt();
		  
		  switch (verify)
		  {
		    case 1:
		    { 
		    	System.out.println ("please Enter your 4-Digit PIN to Confirm Transaction");
		    
		    	int originalPin = 1234;
		    	int attempts = 0;
		    			    
		        while (attempts <3 )
		        {
		        	int enterPin = sc.nextInt();
		        	
		        	if(enterPin == originalPin)
		        	{
		        		System.out.println("PIN Verified Successfully");
		    			
		        		if(money > balance)
		        	    {
		        	        System.out.println("Insufficient Balance");
		        	    }
		        		
		        		else
		        		{
                        balance = balance - money;
                        
                        System.out.println("Transaction Successful");
                        System.out.println("Your Updated Balance is: " + balance);
                        System.out.println("    ");
                        return;
		        		}
		    			break;	
		        		
		        	}
		        	else
		        	{
		        		attempts++;
		    			System.out.println("Incorrect PIN");
		    			
		    			if(attempts < 3)
		    			{
		    			 System.out.println("Try Again");	
		    			}
		            }
		        	
		         }
		        
		    
		    }
		  break;
		  
		  case 2:
		    {
		        System.out.println("Transaction Cancelled. Thank you!");
		        return;
		    } 
		  
	     default:
          
	    	 System.out.println("Invalid Option!");
	    	 System.out.println(" Press Again ");
          break;
		  }
		 }
	 }
    }
  
  
   public static void  deposit(Scanner sc)
   {   
	   while(true)
	   {
	   int money = sc.nextInt();
	   
	   if(money <= 0)
		  {
			  System.out.println("Invalid Ammount.Please Enter Again");
			  
		  }
	   
	   else { 
		 
	     if (money>0)
		  {
			  System.out.println ("you have entered:  " + money);
			  System.out.println ("Press 1 to confirm");
			  System.out.println ("Press 2 to cancle");
		  }
		  
		  
	      int verify = sc.nextInt();
		  
		  switch (verify)
		  {
		    case 1:
		    { 
		    	System.out.println ("please Enter your 4-Digit PIN to Confirm Transaction");
		    
		    	int originalPin = 1234;
		    	int attempts = 0;
		    
		        while (attempts <3 )
		        {
		        	int enterPin = sc.nextInt();
		        	
		        	if(enterPin == originalPin)
		        	{
		        		System.out.println("PIN Verified Successfully");
		    			
		        		balance = balance + money;
		        		
		        		System.out.println("Amount Deposited Successfully");
		        		System.out.println("Your Updated Balance is: " + balance);
		        		System.out.println("    ");
		        	     return;	      		
		        	}
		        	
		        	else
		        	{
		        		attempts++;
		    			System.out.println("Incorrect PIN");
		    			
		    			if(attempts < 3)
		    			{
		    			 System.out.println("Try Again");	
		    		    }
		            }		        	
		        }		    
		    }
		  break;
		  
		  case 2:
		    {
		        System.out.println("Deposite Cancelled. Thank you!");
                return;		    
		    } 
		 
		  
	     default:
          System.out.println("Invalid Option");
          break;
      }
   	    
     }
    } 
   }
  
 }

