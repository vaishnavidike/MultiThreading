package com.linkcode.multithreding.example;

public class Account {
	
	int accno;
	double bankbalance;
	
	public Account(int accno, double bal) {
		this.bankbalance = bal;
		this.accno = accno;
	}
	
	public synchronized void withdraw(double amount) {
		System.out.println("Withdrawing......."+amount);
		this.bankbalance-=amount;
		cheakBalance();
	}
	
	public synchronized void deposit(double amount) {
		System.out.println("deposting......."+amount);
		this.bankbalance+=amount;
		cheakBalance();
		
	}
	
	void cheakBalance() {
		System.out.println("Available Balance:"+this.bankbalance);
		
	}

	

}
