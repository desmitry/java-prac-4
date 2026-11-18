package prac4;

import java.time.LocalDate;

public class Task2 {

    public static void main(String[] args) {
        Task study = new StudyTask("Подготовка к контрольной", "решить задачи по графам", 4,
                LocalDate.of(2026, 11, 25), Task.Status.IN_PROGRESS, "Алгоритмы", 6);
        Task work = new WorkTask("Отчёт по проекту", "собрать отчёт за спринт", 3,
                LocalDate.of(2026, 11, 28), Task.Status.NEW, "Практикум", 4.5);
        Task personal = new PersonalTask("Спортзал", "силовая тренировка", 2,
                LocalDate.of(2026, 11, 20), Task.Status.NEW, "спортзал УрФУ", 90);

        // переменные родительского типа, но вызывается метод фактического класса
        Task[] tasks = { study, work, personal };
        for (Task t : tasks) {
            System.out.println(t.getClass().getSimpleName() + ": " + t.getDescription());
        }

        System.out.println("\ntoString():");
        for (Task t : tasks) System.out.println(t);

        Task studyCopy = new StudyTask("Подготовка к контрольной", "решить задачи по графам", 4,
                LocalDate.of(2026, 11, 25), Task.Status.IN_PROGRESS, "Алгоритмы", 6);
        Task studyOther = new StudyTask("Подготовка к контрольной", "решить задачи по графам", 4,
                LocalDate.of(2026, 11, 25), Task.Status.IN_PROGRESS, "Алгоритмы", 8);

        System.out.println("\nequals() и hashCode():");
        System.out.println("study.equals(studyCopy) = " + study.equals(studyCopy)
                + ", хеши: " + study.hashCode() + " / " + studyCopy.hashCode());
        System.out.println("study.equals(studyOther) = " + study.equals(studyOther) + " (другое число упражнений)");
        System.out.println("study.equals(work) = " + study.equals(work));
    }
}
