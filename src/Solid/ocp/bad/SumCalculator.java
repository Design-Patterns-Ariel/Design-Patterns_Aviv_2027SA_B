package Solid.ocp.bad;

import java.util.List;

public class SumCalculator {
    public double getSum(List<Shape> shapes) {
        double sum = 0;
        for (Shape shape : shapes) sum += getArea(shape);
        return sum;
    }

    private double getArea(Shape shape) {
        if (shape instanceof Square s) return s.getLength() * s.getLength();
        if (shape instanceof Circle c) return Math.PI * c.getRadius() * c.getRadius();
        throw new IllegalArgumentException("Unknown shape");
    }
}
