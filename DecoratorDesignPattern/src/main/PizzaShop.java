package main;

import implementation.ExtraCheeseToppings;
import implementation.PepperCornTopping;
import implementation.PlainPizza;
import interfaces.BasePizza;

public class PizzaShop {

	public static void main(String[] args) {
		System.out.println("========Decorator Design Pattern Start========");
		
		BasePizza pizza1 = new PlainPizza();
		BasePizza pizza2 = new ExtraCheeseToppings(pizza1);
		System.out.println("Order1: "+pizza2.getDescription()+" =Rs."+pizza2.getCost());
		
		BasePizza pizza3= new PepperCornTopping(new PlainPizza());
		System.out.println("Order2:"+pizza3.getDescription()+" =Rs."+pizza3.getCost());
		
		System.out.println("========Decorator Design Pattern end========");
	}

}
