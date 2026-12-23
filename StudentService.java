
package edvyro.students;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StudentService {

    public static final List<String> COURSES =
            List.of("B.Tech", "BCA", "B.Sc.");

    private final Map<String, Student> students =
            new LinkedHashMap<>();

    public void add(Student s) {
        if (s == null) {
            throw new ValidationException("Student cannot be empty.");
        }

        validate(s.getId(), s.getName(), s.getCourse(),
                s.getYear(), s.getMarks());

        if (students.containsKey(s.getId())) {
            throw new ValidationException("Student ID already exists.");
        }

        students.put(s.getId(), s);
    }

    public List<Student> list() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }

        return Optional.ofNullable(students.get(id.trim()));
    }

    public List<Student> searchByName(String text) {
        List<Student> result = new ArrayList<>();

        if (text == null) {
            return result;
        }

        String search = text.trim().toLowerCase();

        for (Student student : students.values()) {
            if (student.getName().toLowerCase().contains(search)) {
                result.add(student);
            }
        }

        return result;
    }

    public void update(String id, String name, String course,
                       int year, int marks) {

        if (id == null || !students.containsKey(id.trim())) {
            throw new ValidationException("Student ID not found.");
        }

        String studentId = id.trim();

        validate(studentId, name, course, year, marks);

        Student updated = new Student(
                studentId, name.trim(), course.trim(), year, marks
        );

        students.put(studentId, updated);
    }

    public void delete(String id) {
        if (id == null || students.remove(id.trim()) == null) {
            throw new ValidationException("Student ID not found.");
        }
    }

    public int count() {
        return students.size();
    }

    public double average() {
        if (students.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (Student student : students.values()) {
            total += student.getMarks();
        }

        return (double) total / students.size();
    }

    public List<Student> topThree() {
        List<Student> result = new ArrayList<>(students.values());

        result.sort(
                Comparator.comparingInt(Student::getMarks)
                        .reversed()
                        .thenComparing(Student::getId)
        );

        return new ArrayList<>(
                result.subList(0, Math.min(3, result.size()))
        );
    }

    static void validate(String id, String name, String course,
                         int year, int marks) {

        if (id == null || !id.matches("S\\d{3}")) {
            throw new ValidationException(
                    "ID must look like S001 (S and three digits)."
            );
        }

        if (name == null || name.trim().length() < 2
                || name.trim().length() > 50) {
            throw new ValidationException(
                    "Name must be between 2 and 50 characters."
            );
        }

        if (course == null || !COURSES.contains(course.trim())) {
            throw new ValidationException(
                    "Course must be B.Tech, BCA or B.Sc."
            );
        }

        if (year < 1 || year > 4) {
            throw new ValidationException(
                    "Year must be between 1 and 4."
            );
        }

        if (marks < 0 || marks > 100) {
            throw new ValidationException(
                    "Marks must be between 0 and 100."
            );
        }
    }
}

