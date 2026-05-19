//package com.bank.controller;
//import com.bank.servicesimpl.SBI;
//import java.util.Scanner;
//
//import com.bank.services.RBI;
//import com.bank.servicesimpl.HDFC;
//import com.bank.servicesimpl.SBI; 
//
//public class userController {
//	public static void main(String[] args) {
//
//		System.out.println("==== Bank Application Start ====");
//
//		RBI rbi = new SBI();
//		Scanner sc = new Scanner(System.in);
//
//		boolean flg = true;
//
//		while (flg) {
//			System.out.println("\n***** MENU *****");
//			System.out.println("1. Create Account");
//			System.out.println("2. Display Account");
//			System.out.println("3. Login");
//			System.out.println("4. Check Balance");
//			System.out.println("5. Deposit Amount");
//			System.out.println("6. Withdraw Amount");
//			System.out.println("7. Update Profile");
//			System.out.println("8. Logout");
//			System.out.println("9. Exit");
//
//			System.out.print("Enter your choice : ");
//			int ch = sc.nextInt();
//
//			switch (ch) {
//			case 1:
//				rbi.createAccount();
//				break;
//
//			case 2:
//				rbi.displayAccountDetails();
//				break;
//
//			case 3:
//				rbi.login();
//				break;
//
//			case 4:
//				rbi.checkBalance();
//				break;
//
//			case 5:
//				rbi.depositeAmount();
//				break;
//
//			case 6:
//				rbi.withdrawlAmount();
//				break;
//
//			case 7:
//				rbi.updateProfile(); 
//				break;
//
//			case 8:
//				rbi.logOut(); 
//				break;
//
//			case 9:
//				System.out.println("User Exit");
//				flg = false;
//				break;
//
//			default:
//				System.out.println("Invalid Choice!");
//			}
//		}
//	}
//}
