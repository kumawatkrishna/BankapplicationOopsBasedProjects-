//package com.bank.servicesimpl;
//
//import java.util.Scanner;
//import com.bank.model.Account;
//import com.bank.services.RBI;
//
//public class HDFC implements RBI {
//
//	boolean isAccCreated = false;
//	boolean isLogin = false;
//
//	Scanner sc = new Scanner(System.in);
//	Account[] accounts = new Account[5];
//	Account currentAccount = null;   // logged-in user
//
//	@Override
//	public void createAccount() {
//
//		System.out.println("Enter the no of accounts user wants to create : ");
//		int n = sc.nextInt();
//
////		if (n <= accounts.length) {
//
//			for (int i = 0; i < n; i++) {
//
//				Account acc = new Account();
//
//				long accNo = genrateAcNumber();
//				acc.setAcNo(accNo);
//				System.out.println("Generated Account Number : " + acc.getAcNo());
//
//				System.out.println("Enter account first name : ");
//				acc.setFirstName(sc.next());
//
//				System.out.println("Enter account last name : ");
//				acc.setLastName(sc.next());
//
//				System.out.println("Enter aadhar card number : ");
//				acc.setAdharNo(sc.next());
//
//				System.out.println("Enter pancard no : ");
//				acc.setPanno(sc.next());
//
//				System.out.println("Enter mobile no : ");
//				acc.setMobailno(sc.nextLong());
//
//				System.out.println("Enter account balance : ");
//				acc.setBalance(sc.nextInt());
//
//				System.out.println("Set UserId : ");
//				acc.setUserId(sc.nextInt());
//
//				System.out.println("Set Password : ");
//				acc.setPwdInNumber(sc.nextInt());
//
//				accounts[i] = acc;
//
//				System.out.println("Account created at index " + i);
//			}
//
//			isAccCreated = true;
//			System.out.println("All Accounts created successfully");
//
//		} else {
//			System.out.println("Account creation limit exceeds!");
//		}
//	}
//
//	public long genrateAcNumber() {
//		return (long) (Math.random() * Math.pow(10, 12));
//	}
//
//	@Override
//	public void displayAccountDetails() {
//
//		System.out.println("All accounts details:");
//
//		for (Account accObj : accounts) {
//			if (accObj != null) {
//				System.out.println(accObj);
//			}
//		}
//	}
//
//	@Override
//	public void login() {
//
//		if (!isAccCreated) {
//			System.out.println("Create account first!");
//			return;
//		}
//
//		System.out.print("Enter UserId : ");
//		int uid = sc.nextInt();
//
//		System.out.print("Enter Password : ");
//		int pwd = sc.nextInt();
//
//		for (Account acc : accounts) {
//
//			if (acc != null &&
//				acc.getUserId() == uid &&
//				acc.getPwdInNumber() == pwd) {
//
//				isLogin = true;
//				currentAccount = acc;
//				System.out.println("Login Successful!");
//				return;
//			}
//		}
//
//		System.out.println("Invalid UserId or Password!");
//	}
//
//	@Override
//	public void checkBalance() {
//
//		if (!isLogin) {
//			System.out.println("Login first!");
//			return;
//		}
//
//		System.out.println("Current Balance : " + currentAccount.getBalance());
//	}
//
//	@Override
//	public void depositeAmount() {
//
//		if (!isLogin) {
//			System.out.println("Login first!");
//			return;
//		}
//
//		System.out.print("Enter amount to deposit : ");
//		int amt = sc.nextInt();
//
//		currentAccount.setBalance(currentAccount.getBalance() + amt);
//
//		System.out.println("Deposit Successful");
//		System.out.println("New Balance : " + currentAccount.getBalance());
//	}
//
//	@Override
//	public void withdrawlAmount() {
//
//		if (!isLogin) {
//			System.out.println("Login first!");
//			return;
//		}
//
//		System.out.print("Enter amount to withdraw : ");
//		int amt = sc.nextInt();
//
//		if (amt <= currentAccount.getBalance()) {
//
//			currentAccount.setBalance(currentAccount.getBalance() - amt);
//
//			System.out.println("Withdrawal Successful");
//			System.out.println("Remaining Balance : " + currentAccount.getBalance());
//
//		} else {
//			System.out.println("Insufficient Balance!");
//		}
//	}
//
//	@Override
//	public void updateProfile() {
//
////		if (!isLogin) {
////			System.out.println("Login first!");
////			return;
////		}
////
////		System.out.println("Enter new mobile number : ");
////		currentAccount.setMobailno(sc.nextLong());
////
////		System.out.println("Profile updated successfully");
//	}
//
//	@Override
//	public void logOut() {
//
//		isLogin = false;
//		currentAccount = null;
//
//		System.out.println("Logged out successfully");
//	}
//}
