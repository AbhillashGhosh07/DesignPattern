package implementation;

import abstractclasses.ToppingDecorator;
import interfaces.BasePizza;

public class ExtraCheeseToppings extends ToppingDecorator{

	public ExtraCheeseToppings(BasePizza pizza) {
		super(pizza);
	}

	@Override
	public String getDescription() {
		return pizza.getDescription()+" Extra Cheese.";
	}

	@Override
	public double getCost() {
		return pizza.getCost()+20;
	}

}
