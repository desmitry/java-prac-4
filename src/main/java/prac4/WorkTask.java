package prac4;

import java.time.LocalDate;
import java.util.Objects;

public class WorkTask extends Task {

    private final String project;
    private final double estimateHours;

    public WorkTask(String title, String description, int priority, LocalDate deadline, Status status,
                    String project, double estimateHours) {
        super(title, description, priority, deadline, status);
        if (estimateHours <= 0) throw new IllegalArgumentException("Оценка в часах должна быть больше 0");
        this.project = Objects.requireNonNull(project);
        this.estimateHours = estimateHours;
    }

    public String getProject() { return project; }
    public double getEstimateHours() { return estimateHours; }

    @Override
    public String getDescription() {
        return super.getDescription() + "; рабочая задача проекта «" + project + "», оценка " + estimateHours + " ч";
    }

    @Override
    public double getEffortHours() {
        return estimateHours;
    }

    @Override
    public String toString() {
        return super.toString() + ", project='" + project + "', estimateHours=" + estimateHours + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        WorkTask t = (WorkTask) o;
        return Double.compare(estimateHours, t.estimateHours) == 0 && project.equals(t.project);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), project, estimateHours);
    }
}
