package com.linkcode.multithreding.example;

public class Wife extends Thread {
	Account acc;

	public Wife(Account acc) {
		
		this.acc = acc;
	}
	
	@Override
	public void run() {
		acc.withdraw(40000);
		acc.deposit(100);
		
	}

}
