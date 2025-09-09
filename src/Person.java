import java.util.Calendar;
import java.util.Objects;

/**
 * Represents a Person with identifying information and formatting/export methods.
 */
public class Person {
    private String firstName;
    private String lastName;
    private final String ID; // immutable
    private String title;
    private int YOB; // 1940–2010

    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        if (!ID.matches("\\d+")) throw new IllegalArgumentException("ID must be digits only.");
        this.ID = ID;
        setYOB(YOB);
        this.title = title;
    }

    public Person(String firstName, String lastName, String ID, int YOB) {
        this(firstName, lastName, ID, "", YOB);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }
    public void setYOB(int YOB) {
        if (YOB < 1940 || YOB > 2010) throw new IllegalArgumentException("YOB must be 1940–2010.");
        this.YOB = YOB;
    }

    public String fullName() { return firstName + " " + lastName; }
    public String formalName() { return title.isEmpty() ? fullName() : title + " " + fullName(); }
    public String getAge() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return String.valueOf(currentYear - YOB);
    }
    public String getAge(int year) { return String.valueOf(year - YOB); }

    public String toCSV() {
        return String.join(",", firstName, lastName, ID, title, String.valueOf(YOB));
    }
    public String toJSON() {
        return String.format("{\"firstName\":\"%s\",\"lastName\":\"%s\",\"ID\":\"%s\",\"title\":\"%s\",\"YOB\":%d}",
                firstName, lastName, ID, title, YOB);
    }
    public String toXML() {
        return String.format("<Person><firstName>%s</firstName><lastName>%s</lastName><ID>%s</ID><title>%s</title><YOB>%d</YOB></Person>",
                firstName, lastName, ID, title, YOB);
    }

    @Override
    public String toString() { return formalName() + " (ID: " + ID + ", YOB: " + YOB + ")"; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return YOB == person.YOB &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(ID, person.ID) &&
                Objects.equals(title, person.title);
    }
    @Override
    public int hashCode() { return Objects.hash(firstName, lastName, ID, title, YOB); }
}