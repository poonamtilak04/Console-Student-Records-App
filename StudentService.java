package edvyro.students;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The rules for student records. No Scanner and no printing here: that keeps the rules easy to test.
 *
 * Rules (from the brief): ID like S001 and unique; name 2 to 50 characters; course B.Tech, BCA or B.Sc.;
 * year 1 to 4; marks 0 to 100.
 */
public class StudentService {
    public static final List<String> COURSES = List.of("B.Tech", "BCA", "B.Sc.");

    private final Map<String, Student> students = new LinkedHashMap<>(); // keeps the order students were added

    /** Check all the rules, then add. Throw ValidationException with a clear message when a rule fails. */
    public void add(Student s) {
        // TODO: validate(...) every field, then refuse a duplicate ID, then put it in the map
        throw new UnsupportedOperationException("TODO: add");
    }

    /** All students in the order they were added. Return a copy so callers cannot change the map. */
    public List<Student> list() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(String id) {
        // TODO
        throw new UnsupportedOperationException("TODO: findById");
    }

    /** Students whose name contains the text, ignoring upper and lower case. */
    public List<Student> searchByName(String text) {
        // TODO
        throw new UnsupportedOperationException("TODO: searchByName");
    }

    /** Same rules as add. Unknown ID: ValidationException. The ID itself never changes. */
    public void update(String id, String name, String course, int year, int marks) {
        // TODO
        throw new UnsupportedOperationException("TODO: update");
    }

    /** Unknown ID: ValidationException. */
    public void delete(String id) {
        // TODO
        throw new UnsupportedOperationException("TODO: delete");
    }

    public int count() {
        return students.size();
    }

    /** Average marks; 0.0 when there are no students. */
    public double average() {
        // TODO: use a loop or students.values().stream().mapToInt(Student::getMarks).average()
        throw new UnsupportedOperationException("TODO: average");
    }

    /** Up to three students, highest marks first. Equal marks: lower ID first. */
    public List<Student> topThree() {
        // TODO: sort a copy with a Comparator (Comparator.comparingInt(...).reversed().thenComparing(...))
        throw new UnsupportedOperationException("TODO: topThree");
    }

    /** One place for every rule. The first rule is done as an example. */
    static void validate(String id, String name, String course, int year, int marks) {
        if (id == null || !id.matches("S\\d{3}")) {
            throw new ValidationException("ID must look like S001 (S and three digits).");
        }
        // TODO: name 2-50 characters after trimming
        // TODO: course must be one of COURSES
        // TODO: year 1-4
        // TODO: marks 0-100
    }
}
