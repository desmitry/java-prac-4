package prac4;

import java.time.LocalDate;
import java.util.Objects;

public class StudyTask extends Task {

    static final double HOURS_PER_EXERCISE = 0.5;

    private final String subject;
    private final int exercises;

    public StudyTask(String title, String description, int priority, LocalDate deadline, Status status,
                     String subject, int exercises) {
        super(title, description, priority, deadline, status);
        if (exercises <= 0) throw new IllegalArgumentException("Число упражнений должно быть больше 0");
        this.subject = Objects.requireNonNull(subject);
        this.exercises = exercises;
    }

    public String getSubject() { return subject; }
    public int getExercises() { return exercises; }

    @Override
    public String getDescription() {
        return super.getDescription() + "; учёба по предмету «" + subject + "», упражнений: " + exercises;
    }

    @Override
    public double getEffortHours() {
        return exercises * HOURS_PER_EXERCISE;
    }

    @Override
    public String toString() {
        return super.toString() + ", subject='" + subject + "', exercises=" + exercises + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        StudyTask t = (StudyTask) o;
        return exercises == t.exercises && subject.equals(t.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), subject, exercises);
    }
}
