package implementation;

import abstractclasses.ToppingDecorator;
import interfaces.BasePizza;

public class MashroomTopping extends ToppingDecorator{
	
	public MashroomTopping(BasePizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		return pizza.getDescription()+" Mashroom.";
	}

	@Override
	public double getCost() {
		return pizza.getCost()+40;
	}
}
