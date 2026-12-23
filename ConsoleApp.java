package edvyro.students;

import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

/** Everything the user sees: the menu, the questions and the printing. */
public class ConsoleApp {
    private final StudentService service;
    private final Scanner in;
    private final PrintStream out;

    public ConsoleApp(StudentService service, Scanner in, PrintStream out) {
        this.service = service;
        this.in = in;
        this.out = out;
    }

    public void run() {
        while (true) {
            out.println();
            out.println("1) Add  2) List  3) Search  4) Update  5) Delete  6) Summary  0) Exit");
            int choice = readInt("Choose: ", 0, 6);
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> printList(service.list());
                    case 3 -> out.println("TODO: ask for text, then printList(service.searchByName(text))");
                    case 4 -> out.println("TODO: ask for the ID, show the record, ask for new values, call service.update(...)");
                    case 5 -> out.println("TODO: ask for the ID, confirm with y/n, call service.delete(...)");
                    case 6 -> out.println("TODO: count, class average (2 decimals) and the top three");
                    default -> {
                        out.println("Goodbye.");
                        return;
                    }
                }
            } catch (ValidationException e) {
                out.println("Not saved: " + e.getMessage());
            }
        }
    }

    /** Done for you as an example of the pattern: ask, read, let the service check, report. */
    private void addStudent() {
        String id = readLine("ID (like S001): ").toUpperCase();
        String name = readLine("Name: ");
        String course = readLine("Course (" + String.join(", ", StudentService.COURSES) + "): ");
        int year = readInt("Year (1-4): ", 1, 4);
        int marks = readInt("Marks (0-100): ", 0, 100);
        service.add(new Student(id, name, course, year, marks));
        out.println("Saved " + id + ".");
    }

    private void printList(List<Student> students) {
        if (students.isEmpty()) {
            out.println("No students.");
            return;
        }
        out.println(String.format("%-5s %-22s %-7s %s  %s", "ID", "Name", "Course", "Y", "Marks"));
        students.forEach(out::println);
    }

    /** Keeps asking until the user types a whole number in range. Typing "abc" never crashes the program. */
    int readInt(String prompt, int min, int max) {
        while (true) {
            String text = readLine(prompt);
            try {
                int value = Integer.parseInt(text);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the message
            }
            out.println("Please type a whole number from " + min + " to " + max + ".");
        }
    }

    String readLine(String prompt) {
        out.print(prompt);
        if (!in.hasNextLine()) {
            throw new IllegalStateException("Input ended."); // Ctrl+D / end of a piped file
        }
        return in.nextLine().trim();
    }
}
