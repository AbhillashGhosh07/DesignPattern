package implementation;

import interfaces.BasePizza;

public class ChickenDominator implements BasePizza {

	@Override
	public String getDescription() {
		return "Chicken Dominator Piza";
	}

	@Override
	public double getCost() {
		return 500.0;
	}

}
