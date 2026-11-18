package prac4;

import java.time.LocalDate;
import java.util.Objects;

public class Task {

    public enum Status { NEW, IN_PROGRESS, DONE }

    private final String title;
    private final String description;
    private final int priority;
    private final LocalDate deadline;
    private Status status;

    public Task(String title, String description, int priority, LocalDate deadline, Status status) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Пустое название");
        if (priority < 1 || priority > 5) throw new IllegalArgumentException("Приоритет должен быть от 1 до 5");
        this.title = title;
        this.description = Objects.requireNonNull(description);
        this.priority = priority;
        this.deadline = Objects.requireNonNull(deadline);
        this.status = Objects.requireNonNull(status);
    }

    public String getTitle() { return title; }
    public String getDescriptionText() { return description; }
    public int getPriority() { return priority; }
    public LocalDate getDeadline() { return deadline; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = Objects.requireNonNull(status); }

    public String getDescription() {
        return "Задача «" + title + "»: " + description + ", приоритет " + priority + ", срок " + deadline;
    }

    // трудоёмкость в часах; у базовой задачи своей оценки нет
    public double getEffortHours() {
        return 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{title='" + title + "', priority=" + priority
                + ", deadline=" + deadline + ", status=" + status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task t = (Task) o;
        return priority == t.priority && title.equals(t.title) && description.equals(t.description)
                && deadline.equals(t.deadline) && status == t.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, priority, deadline, status);
    }
}
