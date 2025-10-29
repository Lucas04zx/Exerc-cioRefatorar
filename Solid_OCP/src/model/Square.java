package model;

public class Square implements Format{
	private double side;
	
	public Square(double side) {
		this.side = side;
	}
	
	public double getSide() {
		return side;
	}

	@Override
	public double Calculate_Area() {
		return this.side * this.side;
	}

	@Override
	public String getName() {
		return "Quadrado";
	}

	@Override
	public String getDetails() {
		return String.format("l: %.2f", this.side);
	}
}
