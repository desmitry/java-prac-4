package prac4;

import java.util.Objects;

public class Rectangle extends Figure {

    private final double width;
    private final double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Стороны должны быть положительными");
        this.width = width;
        this.height = height;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String toString() {
        return super.toString() + ", width=" + width + ", height=" + height + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Rectangle r = (Rectangle) o;
        return Double.compare(width, r.width) == 0 && Double.compare(height, r.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }
}
