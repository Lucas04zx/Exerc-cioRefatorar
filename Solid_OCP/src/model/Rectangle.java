package model;

public class Rectangle implements Format {
	private double width;
	private double height;

	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	@Override
    public double Calculate_Area() {
        return this.width * this.height;
    }

    @Override
    public String getName() {
        return "Retangulo";
    }

	@Override
	public String getDetails() {
		return String.format("l: %.2f a: %.2f", this.width, this.height);
	}
}
