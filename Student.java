package edvyro.students;

/** One student record. It only holds data; the rules live in StudentService. */
public class Student {
    private final String id;
    private String name;
    private String course;
    private int year;
    private int marks;

    public Student(String id, String name, String course, int year, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.year = year;
        this.marks = marks;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getYear() { return year; }
    public int getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setYear(int year) { this.year = year; }
    public void setMarks(int marks) { this.marks = marks; }

    @Override
    public String toString() {
        return String.format("%-5s %-22s %-7s %d  %3d", id, name, course, year, marks);
    }
}
