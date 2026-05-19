package com.bank.model;

public class Account {
	private long acNo;
	private String firstName;
	private String lastName;
	private long Adharno;
	private String Panno;
	private long mobno;
	@Override
	public String toString() {
		return "Account [acNo=" + acNo + ", firstName=" + firstName + ", lastName=" + lastName + ", Adharno=" + Adharno
				+ ", Panno=" + Panno + ", mobno=" + mobno + ", balance=" + balance + ", userId=" + userId
				+ ", pwdInNumber=" + pwdInNumber + "]";
	}
	public long getAcNo() {
		return acNo;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public long getAdharno() {
		return Adharno;
	}
	public String getPanno() {
		return Panno;
	}
	public long getMobno() {
		return mobno;
	}
	public int getBalance() {
		return balance;
	}
	public int getUserId() {
		return userId;
	}
	public int getPwdInNumber() {
		return pwdInNumber;
	}
	public void setAcNo(long acNo) {
		this.acNo = acNo;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void setAdharno(long adharno) {
		Adharno = adharno;
	}
	public void setPanno(String panno) {
		Panno = panno;
	}
	public void setMobno(long mobno) {
		this.mobno = mobno;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public void setPwdInNumber(int pwdInNumber) {
		this.pwdInNumber = pwdInNumber;
	}
	private int balance;
	private int userId;
	private int pwdInNumber;

}
