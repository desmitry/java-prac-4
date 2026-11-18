package prac4;

import java.util.Objects;

// предметная область из ПР 2-3: расчёт площади фигур (участки, детали и т.п.)
public abstract class Figure {

    private final String name;

    protected Figure(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Пустое имя фигуры");
        this.name = name;
    }

    public String getName() { return name; }

    public abstract double area();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "'";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return name.equals(((Figure) o).name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass().getSimpleName(), name);
    }
}
