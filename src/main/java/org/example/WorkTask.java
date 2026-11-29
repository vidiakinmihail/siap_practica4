package org.example;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Рабочая задача. Дополнительное поле — проект (project).
 */
public class WorkTask extends Task {

    private String project;

    public WorkTask(String title, String description, int priority,
                    LocalDate dueDate, boolean done, String project) {
        super(title, description, priority, dueDate, done);
        this.project = project;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | Проект: " + project;
    }

    @Override
    public double getWeight() {
        long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        return priority * 1.5 - daysLeft;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        WorkTask that = (WorkTask) o;
        return Objects.equals(project, that.project);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), project);
    }

    @Override
    public String toString() {
        return "WorkTask{" + super.toString() + ", project='" + project + "'}";
    }
}