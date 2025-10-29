package model;

public class Circle implements Format {
	private double radius;

	public Circle(double radius) {
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}

	@Override
    public double Calculate_Area() {
        return Math.PI * Math.pow(this.radius, 2);
    }

    @Override
    public String getName() {
        return "Círculo";
    }

    @Override
    public String getDetails() {
        return String.format("r: %.2f", this.radius);
    }
    
}
