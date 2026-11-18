package prac4;

import java.time.LocalDate;

public class Task4 {

    public static void main(String[] args) {
        System.out.println("Общий результат: оставшаяся нагрузка в часах = сумма getEffortHours() по задачам со статусом не DONE.");
        System.out.println("StudyTask: упражнения * 0.5 ч, WorkTask: оценка в часах, PersonalTask: минуты / 60.\n");

        Task[] tasks = {
                new StudyTask("Контрольная по графам", "задачи на BFS и Дейкстру", 4,
                        LocalDate.of(2026, 11, 25), Task.Status.IN_PROGRESS, "Алгоритмы", 6),
                new StudyTask("Лабораторная по БД", "оконные функции", 3,
                        LocalDate.of(2026, 12, 3), Task.Status.DONE, "Базы данных", 5),
                new WorkTask("Отчёт по проекту", "собрать отчёт за спринт", 3,
                        LocalDate.of(2026, 11, 28), Task.Status.NEW, "Практикум", 4.5),
                new WorkTask("Код-ревью", "проверить пулл-реквест", 2,
                        LocalDate.of(2026, 11, 19), Task.Status.NEW, "Практикум", 1.5),
                new PersonalTask("Спортзал", "силовая тренировка", 2,
                        LocalDate.of(2026, 11, 20), Task.Status.NEW, "спортзал УрФУ", 90),
                new PersonalTask("Продукты", "купить продукты на неделю", 1,
                        LocalDate.of(2026, 11, 21), Task.Status.NEW, "магазин", 40),
        };

        double remaining = 0;
        for (Task t : tasks) {
            System.out.println(t);
            System.out.println("  " + t.getDescription());
            System.out.printf("  трудоёмкость: %.2f ч%n", t.getEffortHours());
            if (t.getStatus() != Task.Status.DONE) remaining += t.getEffortHours();
        }
        System.out.printf("%nОставшаяся нагрузка: %.2f ч%n", remaining);
    }
}
