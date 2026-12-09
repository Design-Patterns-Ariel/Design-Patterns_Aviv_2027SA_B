package Solid.ocp.good;

public class Circle implements Shape {
    private final double radius;
    public Circle(double radius) { this.radius = radius; }
    public double getRadius() { return radius; }
    public double getArea() { return Math.PI * radius * radius; }
}
