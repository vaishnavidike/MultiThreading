package com.linkcode.multithreding.example2;

public class Main {
	
	public static void main(String[] args) {
		Pizza pizza=new Pizza();
		
		Friends frnds=new Friends(pizza);
		PizzaHut hut=new PizzaHut(pizza);
		
		frnds.start();
		hut.start();
	}

}
