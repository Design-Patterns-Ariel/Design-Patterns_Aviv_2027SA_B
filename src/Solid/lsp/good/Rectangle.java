package Solid.lsp.good;

public record Rectangle(int width, int height) implements Shape {
    public int getArea() { return width * height; }
}
