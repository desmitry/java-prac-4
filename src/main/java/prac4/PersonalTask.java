package prac4;

import java.time.LocalDate;
import java.util.Objects;

public class PersonalTask extends Task {

    private final String place;
    private final int minutes;

    public PersonalTask(String title, String description, int priority, LocalDate deadline, Status status,
                        String place, int minutes) {
        super(title, description, priority, deadline, status);
        if (minutes <= 0) throw new IllegalArgumentException("Длительность должна быть больше 0");
        this.place = Objects.requireNonNull(place);
        this.minutes = minutes;
    }

    public String getPlace() { return place; }
    public int getMinutes() { return minutes; }

    @Override
    public String getDescription() {
        return super.getDescription() + "; личное дело, место: " + place + ", " + minutes + " мин";
    }

    @Override
    public double getEffortHours() {
        return minutes / 60.0;
    }

    @Override
    public String toString() {
        return super.toString() + ", place='" + place + "', minutes=" + minutes + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PersonalTask t = (PersonalTask) o;
        return minutes == t.minutes && place.equals(t.place);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), place, minutes);
    }
}
