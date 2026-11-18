package prac4;

import java.util.Objects;

public class Triangle extends Figure {

    private final double a;
    private final double b;
    private final double c;

    public Triangle(String name, double a, double b, double c) {
        super(name);
        if (a <= 0 || b <= 0 || c <= 0) throw new IllegalArgumentException("Стороны должны быть положительными");
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("Из сторон " + a + ", " + b + ", " + c + " нельзя построить треугольник");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }

    // формула Герона
    @Override
    public double area() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public String toString() {
        return super.toString() + ", a=" + a + ", b=" + b + ", c=" + c + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Triangle t = (Triangle) o;
        return Double.compare(a, t.a) == 0 && Double.compare(b, t.b) == 0 && Double.compare(c, t.c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b, c);
    }
}
