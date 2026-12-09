package Solid.ocp.good;

import java.util.List;

public class SumCalculator {
    public double getSum(List<Shape> shapes) {
        double sum = 0;
        for (Shape shape : shapes) sum += shape.getArea();
        return sum;
    }
}
