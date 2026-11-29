package org.example.Task3;

/**
 * Демонстрация ООП-иерархии (3 задание).
 * Запускать этот файл (ShapesDemo.main).
 */
public class ShapesDemo {

    public static void main(String[] args) {

        // 1. Переменные РОДИТЕЛЬСКОГО типа
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape smallCircle = new Circle(1.5);

        // 2. Массив родительского типа (полиморфизм)
        Shape[] shapes = { circle, rectangle, smallCircle };

        // 3. Один цикл — вызов полиморфных методов
        System.out.println("=== Полиморфный обход массива фигур ===");
        for (Shape s : shapes) {
            System.out.println(s.getDescription());
            System.out.printf("   площадь   = %.2f%n", s.area());
            System.out.printf("   периметр  = %.2f%n", s.perimeter());
        }

        // 4. toString()
        System.out.println("\n=== toString() ===");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        // 5. equals() / hashCode()
        System.out.println("\n=== equals() / hashCode() ===");
        Shape circleCopy = new Circle(5);
        System.out.println("circle.equals(circleCopy) = " + circle.equals(circleCopy));
        System.out.println("hashCode circle           = " + circle.hashCode());
        System.out.println("hashCode circleCopy       = " + circleCopy.hashCode());
        System.out.println("circle.equals(rectangle)  = " + circle.equals(rectangle)
                + "  // разные типы → false");

        // 6. Проверки параметров (демонстрация исключений)
        System.out.println("\n=== Проверка некорректных параметров ===");
        try {
            new Circle(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            new Rectangle(0, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}