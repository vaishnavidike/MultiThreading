package com.linkcode.multithreding.example2;

public class Friends extends Thread {
	
	Pizza pizza;
	
	
	
	public Friends(Pizza pizza) {
		super();
		this.pizza = pizza;
	}



	@Override
	public void run() {
		pizza.orderPizza(5);
	}

}
