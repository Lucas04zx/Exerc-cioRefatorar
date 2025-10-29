package model;

public class Triangle implements Format {
	  private double base;
	    private double height;

	    public Triangle(double base, double height) {
	        this.base = base;
	        this.height = height;
	    }

	    public double getBase() {
	        return base;
	    }

	    public double getHeight() {
	        return height;
	    }
	    
	@Override
	public double Calculate_Area() {
		return (this.base * this.height) / 2;
	}

	@Override
	public String getName() {
	    return "Triângulo";
	}

	@Override
	public String getDetails() {
		return String.format("b: %.2f a: %.2f", this.base, this.height);
	}

}
