package com.linkcode.multithreding;

public class Main {
	
	public static void main(String[] args) {
		Mythread1 mythread1=new Mythread1();
		MyThread2 mythread2=new MyThread2();
		Thread thread=new Thread(mythread2);
		
		mythread1.start();
		thread.start();
		
	}

}
