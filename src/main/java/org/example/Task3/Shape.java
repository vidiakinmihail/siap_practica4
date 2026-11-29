package org.example.Task3;

import java.util.Objects;

/**
 * Базовый класс геометрической фигуры.
 * Демонстрирует инкапсуляцию (все поля private) и абстракцию.
 *
 * Формулы:
 * Круг:          S = 3.14 * r * r,  P = 2 * 3.14 * r
 * Прямоугольник: S = a * b,         P = 2 * (a + b)
 */
public abstract class Shape {

    private String name;       // название фигуры
    private String formula;    // формула площади

    public Shape(String name, String formula) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название фигуры не может быть пустым");
        }
        if (formula == null || formula.isBlank()) {
            throw new IllegalArgumentException("Формула не может быть пустой");
        }
        this.name = name;
        this.formula = formula;
    }

    // Геттеры и сеттеры (инкапсуляция)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название фигуры не может быть пустым");
        }
        this.name = name;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        if (formula == null || formula.isBlank()) {
            throw new IllegalArgumentException("Формула не может быть пустой");
        }
        this.formula = formula;
    }

    // Абстрактные методы для переопределения в наследниках
    public abstract double area();
    public abstract double perimeter();

    /**
     * Общий метод. В наследниках переопределяется и добавляет свои данные.
     */
    public String getDescription() {
        return name + " (формула: " + formula + ")";
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', formula='" + formula + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return Objects.equals(name, shape.name) && Objects.equals(formula, shape.formula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, formula);
    }
}