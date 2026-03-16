package com.blinkit.order;

import java.util.Scanner;

public class Qpizza {

	public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Qpizza");
        System.out.println("Choose City:");
        System.out.println("1 for Gurugram");
        System.out.println("2 for Noida");
        System.out.println("3 for Delhi");
        System.out.println("4 for Chandigarh");

        
        int city = sc.nextInt();

        switch (city) {

            case 1:
                System.out.println("You selected Gurugram location");
                foodMenu(sc);
                break;

            case 2:
                System.out.println("You selected Noida location");
                foodMenu(sc);
                break;

            case 3:
                System.out.println("You selected Delhi location");
                foodMenu(sc);
                break;

            case 4:
                System.out.println("You selected Chandigarh location");
                foodMenu(sc);
                break;

            default:
                System.out.println("Invalid City");
        }
    }

    public static void foodMenu(Scanner sc) {
    	
    	int totalBill = 0;

    	while (true) {
    		
        System.out.println("Choose Food Type:");
        System.out.println("Enter 1 for Veg");
        System.out.println("Enter 2 for Non-Veg");
        System.out.println("Enter 0 for Exit");
      
        
        int opt = sc.nextInt();
        
        if(opt==0) {
        	System.out.println("Final Bill: Rs" + totalBill);
        	System.out.println("Thank you for ordering from Qpizza");
            break;
        }

        
         int price = 0;  
       
        switch (opt) {

            case 1:
                System.out.println("You selected Veg");
                
                System.out.println("Choose Food Type:");
                System.out.println("Enter 1 for small size pizza - Rs 150 ");
                System.out.println("Enter 2 for medium pizza - Rs 250 ");
                System.out.println("Enter 3 for large price - Rs 450 ");
                System.out.println("Enter 4 for veg onion pizza - Rs 350");
                System.out.println("Enter 5 for veg Masroom Pizza - Rs 500");

                
                int vegChoice = sc.nextInt();
                
       

                switch (vegChoice) {

                case 1:
                     price = 150;
                    break;
                
                case 2:
                    price = 250;
                    break;
                
                case 3:
                     price = 450;
                    break;
                
                case 4:
                    price = 350;
                    break;

                case 5:
                    price = 500;
                    break;
                    
                default:
                        System.out.println("Invalid Option");
                }
                break;


            case 2:
                System.out.println("You selected Non-Veg ");
                
                System.out.println("1 for small size pizza - Rs 200");
                System.out.println("2 for medium pizza - Rs 300");
                System.out.println("3 for large pizza - Rs 500");
                System.out.println("4 for non-veg onion pizza - Rs 400");
                System.out.println("5 for non-veg mushroom pizza - Rs 550");
                
            
                int nonVegChoice = sc.nextInt();

                switch (nonVegChoice) {

                    case 1: 
                         price = 150;
                        break;
                    case 2:
                    	price = 250;
                        break;
                    case 3:
                    	price = 450;
                        break;
                    case 4:
                    	price = 350;
                        break;

                    case 5:
                    	price = 500;
                        break;

                    default:
                        System.out.println("Invalid option");
                  }
                  break;
                    
            default:
                System.out.println("Invalid Food Option"); 
               }
         
        if (price > 0) {
            System.out.println("Enter Quantity:");
            int qty = sc.nextInt();

            int itemTotal = price * qty;
            totalBill += itemTotal;

            System.out.println("Item Total: Rs " + itemTotal);
            System.out.println("Current Total Bill: Rs " + totalBill);
        }
    }
    
   } 
    
}
