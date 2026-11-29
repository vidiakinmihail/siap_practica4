package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Иерархия задач: Task → StudyTask, WorkTask, PersonalTask.
 *
 * Расчётная формула «вес задачи» (чем больше — тем важнее):
 *     вес = приоритет × коэффициент_типа − дни_до_срока
 * где:
 *     приоритет          — целое число 1..5 (из базового класса);
 *     коэффициент_типа   — StudyTask = 1.0, WorkTask = 1.5, PersonalTask = 0.8;
 *     дни_до_срока      — сколько дней осталось до срока (если срок в прошлом — отрицательное число).
 *
 * Метод getWeight() переопределяется в наследниках, поэтому его результат
 * тоже зависит от фактического типа объекта (полиморфизм).
 */
public class Task {

    protected String title;        // название
    protected String description;  // описание
    protected int priority;        // приоритет 1..5
    protected LocalDate dueDate;   // срок
    protected boolean done;        // статус: выполнена или нет

    public Task(String title, String description, int priority, LocalDate dueDate, boolean done) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.done = done;
    }

    /**
     * Общий метод. В наследниках переопределяется и добавляет свои поля.
     */
    public String getDescription() {
        return "Задача: " + title + " — " + description
                + " (приоритет " + priority + ", срок " + dueDate + ", "
                + (done ? "выполнена" : "не выполнена") + ")";
    }

    /**
     * Расчёт «веса» задачи. Базовая версия — коэффициент 1.0.
     * В наследниках переопределяется своим коэффициентом.
     */
    public double getWeight() {
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        return priority * 1.0 - daysLeft;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{title='" + title + "', priority=" + priority
                + ", dueDate=" + dueDate + ", done=" + done + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return priority == task.priority
                && done == task.done
                && Objects.equals(title, task.title)
                && Objects.equals(description, task.description)
                && Objects.equals(dueDate, task.dueDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, priority, dueDate, done);
    }
}