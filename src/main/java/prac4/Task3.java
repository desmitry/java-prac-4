package prac4;

// программа из практических работ 2-3 (площадь треугольника), переделанная на классы
public class Task3 {

    public static void main(String[] args) {
        System.out.println("Предметная область: расчёт площади фигур. Фигура имеет имя и умеет считать свою площадь.");
        System.out.println("Треугольник задаётся тремя сторонами (формула Герона), прямоугольник - шириной и высотой.\n");

        Figure single = new Triangle("T1", 3, 4, 5);   // переменная родительского типа
        System.out.println("Figure single = " + single + ", площадь = " + single.area());

        Figure[] figures = {
                single,
                new Rectangle("R1", 2, 3.5),
                new Triangle("T2", 5, 5, 6),
                new Rectangle("R2", 4, 4),
        };

        System.out.println("\nМассив Figure[]:");
        double total = 0;
        for (Figure f : figures) {
            double s = f.area();   // вызывается area() фактического класса
            System.out.printf("%s -> площадь %.4f%n", f, s);
            total += s;
        }
        System.out.printf("Суммарная площадь: %.4f%n", total);

        System.out.println("\nequals() и hashCode():");
        Figure same = new Triangle("T1", 3, 4, 5);
        Figure renamed = new Triangle("T3", 3, 4, 5);
        System.out.println("T1.equals(копия T1) = " + single.equals(same) + ", хеши: " + single.hashCode() + " / " + same.hashCode());
        System.out.println("T1.equals(T3 с теми же сторонами) = " + single.equals(renamed));
        System.out.println("T1.equals(R1) = " + single.equals(figures[1]));

        System.out.println("\nПроверка параметров:");
        try {
            new Triangle("bad", 1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Rectangle("bad", -1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("""

                Инкапсуляция: поля фигур private и final, значения проверяются в конструкторе, поэтому
                некорректный объект создать нельзя, а читать стороны можно только через геттеры.
                Наследование: Triangle и Rectangle наследуют от Figure имя и общие методы.
                Переопределение: каждый наследник задаёт свою area(), toString(), equals() и hashCode().
                Полиморфизм: в цикле по Figure[] вызывается area() того класса, которым объект создан.""");
    }
}
