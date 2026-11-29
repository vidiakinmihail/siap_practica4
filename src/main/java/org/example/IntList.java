package org.example;

/**
 * Класс IntList — простой список целых чисел на основе массива.
 * Демонстрирует принципы ООП: инкапсуляция (закрытое поле), работа с исключениями.
 */
public class IntList {

    // Закрытый массив целых чисел — инкапсуляция
    private final int[] data;

    /**
     * Конструктор принимает длину массива.
     * Если длина некорректна (<= 0), выбрасываем стандартное исключение.
     */
    public IntList(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Некорректное значение");
        }
        this.data = new int[length];
    }

    /**
     * Запись значения по индексу.
     * Проверяем индекс на допустимость.
     */
    public void set(int index, int value) {
        if (index < 0 || index >= data.length) {
            throw new IllegalArgumentException("Некорректное значение");
        }
        data[index] = value;
    }

    /**
     * Получение количества элементов.
     */
    public int size() {
        return data.length;
    }

    /**
     * Поиск минимума.
     */
    public int min() {
        if (data.length == 0) {
            throw new IllegalArgumentException("Некорректное значение");
        }
        int min = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) {
                min = data[i];
            }
        }
        return min;
    }

    /**
     * Поиск максимума.
     */
    public int max() {
        if (data.length == 0) {
            throw new IllegalArgumentException("Некорректное значение");
        }
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }
        return max;
    }

    /**
     * Вычисление среднего арифметического.
     */
    public double average() {
        if (data.length == 0) {
            throw new IllegalArgumentException("Некорректное значение");
        }
        int sum = 0;
        for (int value : data) {
            sum += value;
        }
        return (double) sum / data.length;
    }

    /**
     * Печать списка.
     */
    public void print() {
        System.out.print("IntList: [");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    /**
     * Точка входа для демонстрации работы класса.
     */
    public static void main(String[] args) {
        // Создаём несколько объектов
        IntList list1 = new IntList(5);
        list1.set(0, 10);
        list1.set(1, -3);
        list1.set(2, 7);
        list1.set(3, 0);
        list1.set(4, 42);

        IntList list2 = new IntList(3);
        list2.set(0, 5);
        list2.set(1, 5);
        list2.set(2, 5);

        // Демонстрация работы каждого метода
        System.out.println("=== Список 1 ===");
        list1.print();
        System.out.println("Количество элементов: " + list1.size());
        System.out.println("Минимум: " + list1.min());
        System.out.println("Максимум: " + list1.max());
        System.out.println("Среднее: " + list1.average());

        System.out.println("\n=== Список 2 ===");
        list2.print();
        System.out.println("Количество элементов: " + list2.size());
        System.out.println("Минимум: " + list2.min());
        System.out.println("Максимум: " + list2.max());
        System.out.println("Среднее: " + list2.average());

        // Демонстрация выброса исключений
        System.out.println("\n=== Проверка исключений ===");
        try {
            new IntList(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании: " + e.getMessage());
        }

        try {
            list1.set(10, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при записи: " + e.getMessage());
        }
    }
}