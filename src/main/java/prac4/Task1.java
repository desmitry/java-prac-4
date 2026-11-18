package prac4;

public class Task1 {

    public static void main(String[] args) {
        DoubleList a = new DoubleList(5);
        double[] data = { 2.0, 8.0, -3.5, 4.0, 0.0 };
        for (int i = 0; i < data.length; i++) a.set(i, data[i]);
        demo("a", a);

        DoubleList b = new DoubleList(3);
        b.set(0, -1.0);
        b.set(1, -7.25);
        b.set(2, 0.0);
        demo("b", b);

        DoubleList empty = new DoubleList(0);
        demo("empty", empty);

        System.out.println("\nПроверка ошибок:");
        try {
            a.set(5, 1.0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("a.set(5, 1.0): " + e.getMessage());
        }
        try {
            new DoubleList(-2);
        } catch (IllegalArgumentException e) {
            System.out.println("new DoubleList(-2): " + e.getMessage());
        }
    }

    static void demo(String name, DoubleList list) {
        System.out.println("\nСписок " + name + ":");
        list.print();
        System.out.println("Количество элементов: " + list.size());
        try {
            System.out.println("Минимум: " + list.min());
            System.out.println("Максимум: " + list.max());
        } catch (IllegalStateException e) {
            System.out.println("Минимум/максимум: " + e.getMessage());
        }
        try {
            System.out.printf("Среднее геометрическое положительных: %.4f%n", list.geometricMean());
        } catch (IllegalStateException e) {
            System.out.println("Среднее геометрическое: " + e.getMessage());
        }
    }
}
