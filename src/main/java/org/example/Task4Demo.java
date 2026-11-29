package org.example;

import java.time.LocalDate;

/**
 * Задание 4. Демонстрация работы с массивом родительского типа.
 *
 * Предметная область: Менеджер задач.
 * Расчет общего результата: "Суммарная загруженность" — сумма весов всех задач.
 * Способ расчёта: вес каждой задачи вычисляется полиморфным методом getWeight()
 * по формуле: вес = приоритет × коэффициент_типа − дни_до_срока.
 * Коэффициенты: StudyTask=1.0, WorkTask=1.5, PersonalTask=0.8.
 */
public class Task4Demo {

    public static void main(String[] args) {

        // 1. Создаем массив родительского типа (Task)
        Task[] tasks = new Task[6];

        // 2. Размещаем минимум по два объекта каждого производного класса
        // (2 StudyTask)
        tasks[0] = new StudyTask(
                "Сдать лабу по ООП",
                "Написать код для 3 и 4 задания",
                5, LocalDate.now().plusDays(2), false, "ООП"
        );
        tasks[1] = new StudyTask(
                "Подготовка к зачету",
                "Повторить теорию по матанализу",
                4, LocalDate.now().plusDays(5), false, "Математика"
        );

        // (2 WorkTask)
        tasks[2] = new WorkTask(
                "Созвон с заказчиком",
                "Обсудить правки в ТЗ",
                5, LocalDate.now().plusDays(1), false, "Проект 'Альфа'"
        );
        tasks[3] = new WorkTask(
                "Написание кода",
                "Закрыть текущий спринт",
                3, LocalDate.now().plusDays(4), false, "Проект 'Бета'"
        );

        // (2 PersonalTask)
        tasks[4] = new PersonalTask(
                "Сходить в спортзал",
                "Тренировка ног",
                2, LocalDate.now().plusDays(3), true, "Спорт"
        );
        tasks[5] = new PersonalTask(
                "Купить продукты",
                "Молоко, хлеб, яйца",
                3, LocalDate.now().plusDays(1), false, "Быт"
        );

        double totalResult = 0.0;

        System.out.println("=== Обработка массива задач ===");

        // 3. Обрабатываем весь массив ОДНИМ циклом
        for (Task task : tasks) {
            // 4. Вызываем общий переопределенный метод (полиморфизм)
            System.out.println(task.getDescription());

            // 5. Выводим объект через toString()
            System.out.println("    [ToString]: " + task.toString());

            // 6. Накапливаем общий результат
            totalResult += task.getWeight();

            System.out.println(); // пустая строка для красоты
        }

        // 6. Выводим итоговый результат
        System.out.println("========================================");
        System.out.println("Суммарная загруженность (сумма весов всех задач) = " + totalResult);
        System.out.println("========================================");
    }
}