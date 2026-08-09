package com.linkcode.multithreding.example2;

public class PizzaHut extends Thread{
	
Pizza pizza;
	
	
	
	public PizzaHut(Pizza pizza) {
		super();
		this.pizza = pizza;
	}



	@Override
	public void run() {
		pizza.makePizza(105);
	}


}
