package org.example;

import java.time.LocalDate;

/**
 * Демонстрация иерархии Task → StudyTask, WorkTask, PersonalTask.
 * Содержит точку входа main().
 *
 * Расчётная формула «вес задачи»:
 *     вес = приоритет × коэффициент_типа − дни_до_срока
 * Коэффициенты: StudyTask = 1.0, WorkTask = 1.5, PersonalTask = 0.8.
 */
public class TaskDemo {

    public static void main(String[] args) {

        // 1. Экземпляры в переменных РОДИТЕЛЬСКОГО типа
        Task t1 = new StudyTask(
                "Сдать лабораторную",
                "Написать отчёт по ООП",
                4,
                LocalDate.now().plusDays(3),
                false,
                "ООП"
        );

        Task t2 = new WorkTask(
                "Закрыть спринт",
                "Завершить задачи текущего спринта",
                5,
                LocalDate.now().plusDays(1),
                false,
                "Проект 'Альфа'"
        );

        Task t3 = new PersonalTask(
                "Сходить в спортзал",
                "Тренировка ног",
                2,
                LocalDate.now().plusDays(5),
                true,
                "Спорт"
        );

        // 2. Массив родительского типа
        Task[] tasks = { t1, t2, t3 };

        // 3. Полиморфизм getDescription()
        System.out.println("=== getDescription(): результат зависит от фактического типа ===");
        for (Task t : tasks) {
            System.out.println(t.getDescription());
        }

        // 4. Полиморфизм getWeight()
        System.out.println("\n=== getWeight(): вес = приоритет × коэффициент − дни_до_срока ===");
        System.out.println("Коэффициенты: StudyTask=1.0, WorkTask=1.5, PersonalTask=0.8\n");
        for (Task t : tasks) {
            System.out.printf("%-18s вес = %.2f%n",
                    t.getClass().getSimpleName(), t.getWeight());
        }

        // 5. toString()
        System.out.println("\n=== toString() ===");
        for (Task t : tasks) {
            System.out.println(t);
        }

        // 6. equals()/hashCode()
        System.out.println("\n=== equals()/hashCode() ===");
        Task sameAsT1 = new StudyTask(
                "Сдать лабораторную",
                "Написать отчёт по ООП",
                4,
                LocalDate.now().plusDays(3),
                false,
                "ООП"
        );

        System.out.println("t1.equals(sameAsT1) = " + t1.equals(sameAsT1));
        System.out.println("hashCode t1        = " + t1.hashCode());
        System.out.println("hashCode sameAsT1  = " + sameAsT1.hashCode());
        System.out.println("t1.equals(t2)      = " + t1.equals(t2) + "  // разные типы → false");
    }
}