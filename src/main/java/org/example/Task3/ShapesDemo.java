package org.example.Task3;

import java.util.Scanner;

/**
 * Демонстрация ООП-иерархии (3 задание).
 * Переработанная программа из предыдущей практической работы
 * с использованием классов Shape, Circle и Rectangle.
 */
public class ShapesDemo {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt();
            switch (choice) {
                case 1 -> performCircleCalculation();
                case 2 -> performRectangleCalculation();
                case 3 -> demonstratePolymorphism();
                case 4 -> printAboutProgram();
                case 5 -> printAboutDeveloper();
                case 6 -> {
                    System.out.println("Выход из программы. До свидания!");
                    running = false;
                }
                default -> System.out.println("Ошибка: такого пункта меню нет. Попробуйте снова.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("        ГЛАВНОЕ МЕНЮ ПРОГРАММЫ");
        System.out.println("========================================");
        System.out.println("1. Выполнить расчёт для круга");
        System.out.println("2. Выполнить расчёт для прямоугольника");
        System.out.println("3. Демонстрация массива фигур, toString(), equals() и hashCode()");
        System.out.println("4. Информация о программе");
        System.out.println("5. Информация о разработчике");
        System.out.println("6. Выход");
        System.out.println("========================================");
    }

    static void performCircleCalculation() {
        System.out.println("\n--- Расчёт параметров круга: S = 3.14 * r * r ---");
        Double r = readDouble("Введите радиус (r > 0), или 'exit' для отмены: ");
        if (r == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        try {
            // Переменная родительского типа Shape хранит объект Circle
            Shape shape = new Circle(r);
            outputResult(shape);
        } catch (IllegalArgumentException e) {
            System.out.println("Расчёт отменён: " + e.getMessage());
        }
    }

    static void performRectangleCalculation() {
        System.out.println("\n--- Расчёт параметров прямоугольника: S = a * b ---");
        Double a = readDouble("Введите сторону a (a > 0), или 'exit' для отмены: ");
        if (a == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        Double b = readDouble("Введите сторону b (b > 0), или 'exit' для отмены: ");
        if (b == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        try {
            // Переменная родительского типа Shape хранит объект Rectangle
            Shape shape = new Rectangle(a, b);
            outputResult(shape);
        } catch (IllegalArgumentException e) {
            System.out.println("Расчёт отменён: " + e.getMessage());
        }
    }

    /**
     * Общий метод вывода результата для любой фигуры (полиморфизм).
     */
    static void outputResult(Shape shape) {
        System.out.println(shape.getDescription());
        System.out.printf("Площадь  = %.2f%n", shape.area());
        System.out.printf("Периметр = %.2f%n", shape.perimeter());
        System.out.println("toString = " + shape);
    }

    /**
     * Демонстрация массива родительского типа, полиморфизма, toString(), equals() и hashCode().
     */
    static void demonstratePolymorphism() {
        // 1. Переменные родительского типа
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape smallCircle = new Circle(1.5);

        // 2. Массив родительского типа с объектами наследников
        Shape[] shapes = { circle, rectangle, smallCircle };

        // 3. Обработка массива одним циклом с вызовом переопределённых методов
        System.out.println("\n=== Полиморфный обход массива фигур ===");
        for (Shape s : shapes) {
            System.out.println(s.getDescription());
            System.out.printf("   площадь  = %.2f%n", s.area());
            System.out.printf("   периметр = %.2f%n", s.perimeter());
        }

        // 4. Демонстрация toString()
        System.out.println("\n=== toString() ===");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        // 5. Демонстрация equals() и согласованного hashCode()
        System.out.println("\n=== equals() и hashCode() ===");
        Shape circleCopy = new Circle(5);
        System.out.println("circle.equals(circleCopy) = " + circle.equals(circleCopy));
        System.out.println("hashCode circle           = " + circle.hashCode());
        System.out.println("hashCode circleCopy       = " + circleCopy.hashCode());
        System.out.println("circle.equals(rectangle)  = " + circle.equals(rectangle)
                + "  // разные типы -> false");
    }

    static int readInt() {
        while (true) {
            System.out.print("Выберите пункт меню: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return 6;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число (или 'exit' для выхода).");
            }
        }
    }

    static Double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введено не число. Попробуйте снова.");
            }
        }
    }

    static void printAboutProgram() {
        System.out.println("\n--- О программе ---");
        System.out.println("Название: Калькулятор геометрических фигур (ООП)");
        System.out.println("Назначение: расчёт площади и периметра круга (S = 3.14 * r * r) и прямоугольника (S = a * b)");
        System.out.println("            с использованием иерархии классов Shape -> Circle, Rectangle.");
    }

    static void printAboutDeveloper() {
        System.out.println("\n--- О разработчике ---");
        System.out.println("Студент: Видякин Михаил Александрович");
        System.out.println("Группа: РИ-250912");
        System.out.println("Учебное заведение: УрФУ");
    }
}
