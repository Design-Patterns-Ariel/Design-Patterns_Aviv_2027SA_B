package Solid.isp.good;

public record Triangle(double base, double height) implements Shape {
    public double getArea() { return base * height / 2; }
}
