package implementation;

import interfaces.BasePizza;

public class TandoorDelight implements BasePizza {

	@Override
	public String getDescription() {
		return "Tandoor Delight Pizza";
	}

	@Override
	public double getCost() {
		return 400.0;
	}

}
