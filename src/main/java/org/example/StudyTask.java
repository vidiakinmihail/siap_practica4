package org.example;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Учебная задача. Дополнительное поле — предмет (subject).
 */
public class StudyTask extends Task {

    private String subject;

    public StudyTask(String title, String description, int priority,
                     LocalDate dueDate, boolean done, String subject) {
        super(title, description, priority, dueDate, done);
        this.subject = subject;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | Предмет: " + subject;
    }

    @Override
    public double getWeight() {
        long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        return priority * 1.0 - daysLeft;
    }

    // equals/hashCode переопределяем, потому что появилось новое поле subject
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        StudyTask that = (StudyTask) o;
        return Objects.equals(subject, that.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), subject);
    }

    @Override
    public String toString() {
        return "StudyTask{" + super.toString() + ", subject='" + subject + "'}";
    }
}