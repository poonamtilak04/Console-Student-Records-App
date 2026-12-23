package edvyro.students;

import java.util.List;
import java.util.function.Supplier;

/**
 * A quick self-check without any test library:  java -cp out edvyro.students.SelfCheck
 * It uses the eight sample students from sample_students.csv. Task 3 teaches proper JUnit tests.
 */
public class SelfCheck {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        StudentService s = new StudentService();
        try {
            s.add(new Student("S001", "Aarav Shetty", "B.Tech", 2, 78));
            s.add(new Student("S002", "Diya Menon", "BCA", 1, 91));
            s.add(new Student("S003", "Kabir Joshi", "B.Sc.", 3, 64));
            s.add(new Student("S004", "Meera Iyer", "B.Tech", 4, 88));
            s.add(new Student("S005", "Rohan Das", "BCA", 2, 55));
            s.add(new Student("S006", "Sana Qureshi", "B.Sc.", 1, 91));
            s.add(new Student("S007", "Vikram Rao", "B.Tech", 3, 73));
            s.add(new Student("S008", "Isha Kapoor", "BCA", 4, 82));
        } catch (RuntimeException e) {
            System.out.println("Could not add the sample students (" + e.getMessage() + "). Finish add() first.");
        }
        check("8 students added", () -> s.count() == 8);
        check("class average is 77.75", () -> Math.abs(s.average() - 77.75) < 0.001);
        check("top three are S002, S006, S004", () -> ids(s.topThree()).equals(List.of("S002", "S006", "S004")));
        check("search \"RA\" ignores case: S001, S004, S007", () -> ids(s.searchByName("RA")).equals(List.of("S001", "S004", "S007")));
        check("findById finds S003", () -> s.findById("S003").map(Student::getName).orElse("").equals("Kabir Joshi"));
        check("duplicate ID is refused", () -> throwsValidation(() -> s.add(new Student("S001", "Copy Person", "BCA", 1, 50))));
        check("marks 101 are refused", () -> throwsValidation(() -> s.add(new Student("S009", "New Person", "BCA", 1, 101))));
        check("year 5 is refused", () -> throwsValidation(() -> s.add(new Student("S009", "New Person", "BCA", 5, 60))));
        check("course MBA is refused", () -> throwsValidation(() -> s.add(new Student("S009", "New Person", "MBA", 1, 60))));
        check("a one-letter name is refused", () -> throwsValidation(() -> s.add(new Student("S009", "A", "BCA", 1, 60))));
        check("bad ID format is refused", () -> throwsValidation(() -> s.add(new Student("1009", "New Person", "BCA", 1, 60))));
        check("update changes marks", () -> {
            s.update("S005", "Rohan Das", "BCA", 2, 95);
            return s.findById("S005").get().getMarks() == 95 && s.topThree().get(0).getId().equals("S005");
        });
        check("update of an unknown ID is refused", () -> throwsValidation(() -> s.update("S099", "No One", "BCA", 1, 50)));
        check("delete removes the student", () -> {
            s.delete("S008");
            return s.count() == 7 && s.findById("S008").isEmpty();
        });
        check("average of an empty service is 0", () -> new StudentService().average() == 0.0);
        System.out.printf("%n%d passed, %d failed%n", passed, failed);
        System.exit(failed == 0 ? 0 : 1);
    }

    private static List<String> ids(List<Student> list) {
        return list.stream().map(Student::getId).toList();
    }

    private static boolean throwsValidation(Runnable action) {
        try {
            action.run();
            return false;
        } catch (ValidationException expected) {
            return true;
        }
    }

    private static void check(String name, Supplier<Boolean> test) {
        boolean ok;
        String detail = "";
        try {
            ok = test.get();
        } catch (RuntimeException e) {
            ok = false;
            detail = "  (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")";
        }
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + detail);
    }
}
