package prac4;

import java.util.Arrays;
import java.util.Scanner;

// программа из практических работ 2-3 (площадь треугольника): то же меню и ввод,
// но расчёт теперь идёт через классы Figure, Triangle, Rectangle
public class Task3 {

    public static void main(String[] args) {
        Figure[] figures = new Figure[0];   // массив родительского типа
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                switch (scanner.next()) {
                    case "1" -> figures = add(figures, readTriangle(scanner));
                    case "2" -> figures = add(figures, readRectangle(scanner));
                    case "3" -> printFigures(figures);
                    case "4" -> printAbout();
                    case "5" -> printDeveloper();
                    case "0" -> running = false;
                    default -> System.out.println("Нет такого пункта, введите 1-5 или 0.");
                }
            }
            System.out.println("Выход из программы.");
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("1 - рассчитать треугольник");
        System.out.println("2 - рассчитать прямоугольник");
        System.out.println("3 - показать все фигуры");
        System.out.println("4 - информация о программе");
        System.out.println("5 - информация о разработчике");
        System.out.println("0 - выход");
        System.out.print("Выберите пункт: ");
    }

    static void printAbout() {
        System.out.println("""
                Предметная область: расчёт площади фигур. Фигура имеет имя и умеет считать свою площадь.
                Треугольник задаётся тремя сторонами (формула Герона: S = sqrt(p(p-a)(p-b)(p-c)), p = (a+b+c)/2),
                прямоугольник - шириной и высотой (S = a * b). Посчитанные фигуры хранятся в массиве Figure[].

                Инкапсуляция: поля фигур private и final, значения проверяются в конструкторе, поэтому
                некорректный объект создать нельзя, а читать стороны можно только через геттеры.
                Наследование: Triangle и Rectangle наследуют от Figure имя и общие методы.
                Переопределение: каждый наследник задаёт свою area(), toString(), equals() и hashCode().
                Полиморфизм: в цикле по Figure[] вызывается area() того класса, которым объект создан.""");
    }

    static void printDeveloper() {
        System.out.println("Разработчик: desmitry");
    }

    // повторяет ввод, пока конструктор не примет стороны; null - пользователь вернулся в меню
    static Figure readTriangle(Scanner scanner) {
        while (true) {
            String name = readName(scanner);
            if (name == null) return null;
            Double a = readSide(scanner, "a");
            if (a == null) return null;
            Double b = readSide(scanner, "b");
            if (b == null) return null;
            Double c = readSide(scanner, "c");
            if (c == null) return null;
            try {
                return new Triangle(name, a, b, c);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите данные заново.");
            }
        }
    }

    static Figure readRectangle(Scanner scanner) {
        String name = readName(scanner);
        if (name == null) return null;
        Double width = readSide(scanner, "ширина");
        if (width == null) return null;
        Double height = readSide(scanner, "высота");
        if (height == null) return null;
        return new Rectangle(name, width, height);
    }

    static String readName(Scanner scanner) {
        System.out.print("Название фигуры одним словом (0 - в меню): ");
        String name = scanner.next();
        return name.equals("0") ? null : name;
    }

    // спрашивает, пока не введут положительное число; null, если ввели 0 (возврат в меню)
    static Double readSide(Scanner scanner, String name) {
        while (true) {
            System.out.print("Введите " + name + " (0 - в меню): ");
            String s = scanner.next();
            double value;
            try {
                value = Double.parseDouble(s.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести число.");
                continue;
            }
            if (value == 0) return null;
            if (value < 0) {
                System.out.println("Ошибка: значение должно быть положительным.");
                continue;
            }
            return value;
        }
    }

    // одинаковую фигуру (equals) второй раз не сохраняем
    static Figure[] add(Figure[] figures, Figure figure) {
        if (figure == null) return figures;
        System.out.println(figure);
        System.out.printf("Площадь S = %.4f, hashCode = %d%n", figure.area(), figure.hashCode());
        for (Figure f : figures) {
            if (f.equals(figure)) {
                System.out.println("Такая фигура уже есть: equals() = true, хеши " + f.hashCode() + " / " + figure.hashCode()
                        + ". Повторно не сохранена.");
                return figures;
            }
        }
        Figure[] result = Arrays.copyOf(figures, figures.length + 1);
        result[figures.length] = figure;
        return result;
    }

    static void printFigures(Figure[] figures) {
        if (figures.length == 0) {
            System.out.println("Фигур пока нет, сначала выполните расчёт.");
            return;
        }
        double total = 0;
        for (Figure f : figures) {
            double s = f.area();   // вызывается area() фактического класса
            System.out.printf("%s -> площадь %.4f%n", f, s);
            total += s;
        }
        System.out.printf("Фигур: %d, суммарная площадь: %.4f%n", figures.length, total);
    }
}
