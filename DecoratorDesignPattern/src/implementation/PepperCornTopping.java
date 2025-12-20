package implementation;

import abstractclasses.ToppingDecorator;
import interfaces.BasePizza;

public class PepperCornTopping extends ToppingDecorator{
	
	public PepperCornTopping(BasePizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		return pizza.getDescription()+" Pepperoni.";
	}

	@Override
	public double getCost() {
		return pizza.getCost()+50;
	}
}
