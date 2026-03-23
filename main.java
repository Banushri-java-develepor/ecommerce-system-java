package ecommerce;

import java.util.Scanner;

import ecommerce.login.adminlogin;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("===== ECOMMERCE - GROCERY SHOP =====");
	        System.out.println("1. Register");
	        System.out.println("2. Admin Login");
	        System.out.println("3. Customer Login");
	        System.out.println("4. Exit");

	        System.out.print("Enter your choice: ");
	        int choice = sc.nextInt();
	        sc.nextLine(); // clear buffer

	        switch (choice) {

	            case 1:
	                // Guest → Register
	                new Register().registerUser();
	                break;

	            case 2:
//	            	Admin -> Login
	            	Register r = new Register();
	            	Register.adminlogin ad = r.new adminlogin();
	            	ad.adminlg();
	            	break;
	            case 3:
	                //  Customer → Login
	                new login().loginUser();
	                break;

  	            case 4:
	                System.out.println("Thank you! Exiting...");
	                System.exit(0);

	            default:
	                System.out.println("Invalid choice. Try again.");
	        }
	    }
    }
}