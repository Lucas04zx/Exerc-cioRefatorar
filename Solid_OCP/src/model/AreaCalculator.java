package model;

import java.util.ArrayList;
import java.util.List;

public class AreaCalculator {

    private List<String> areas = new ArrayList<String>();

    public double calculateArea(Format shape) {
        
        double area = shape.Calculate_Area();

        areas.add(String.format("%s %s = %.2f", 
            shape.getName(), shape.getDetails(), area));

        return area;
    }
    
    public List<String> getAreas() {
        return new ArrayList<String>(areas);
    }
}