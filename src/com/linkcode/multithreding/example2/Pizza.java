package com.linkcode.multithreding.example2;

public class Pizza {
	int noOfPizza;
	
	public synchronized void orderPizza(int no) {
		System.out.println("Ordering " +no+ " Pizzas.");
		if(noOfPizza<no) {
			System.out.println("We Preparing your order Please wait.........");
			try {
				this.wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println(no+" Pizzas Deliverd Successfully.......");
		noOfPizza-=no;
		System.out.println("Thank you!..");
		
	}
	
  public synchronized void makePizza(int no) {
    	System.out.println("Makeing 10 Pizzas......");
    
    	this.noOfPizza+=no;
    	this.notify();
		
	}

}
