package Solid.lsp.good;

public record Square(int side) implements Shape {
    public int getArea() { return side * side; }
}
