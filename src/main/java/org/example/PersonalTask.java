package org.example;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Личная задача. Дополнительное поле — категория (category).
 */
public class PersonalTask extends Task {

    private String category;

    public PersonalTask(String title, String description, int priority,
                        LocalDate dueDate, boolean done, String category) {
        super(title, description, priority, dueDate, done);
        this.category = category;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | Категория: " + category;
    }

    @Override
    public double getWeight() {
        long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        return priority * 0.8 - daysLeft;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PersonalTask that = (PersonalTask) o;
        return Objects.equals(category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), category);
    }

    @Override
    public String toString() {
        return "PersonalTask{" + super.toString() + ", category='" + category + "'}";
    }
}