
package edvyro.students;

import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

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
            out.println("===== STUDENT RECORDS MANAGEMENT =====");
            out.println("1) Add");
            out.println("2) List");
            out.println("3) Search");
            out.println("4) Update");
            out.println("5) Delete");
            out.println("6) Summary");
            out.println("0) Exit");

            int choice = readInt("Choose: ", 0, 6);

            try {
                switch (choice) {
                    case 1 -> addStudent();

                    case 2 -> printList(service.list());

                    case 3 -> searchStudent();

                    case 4 -> updateStudent();

                    case 5 -> deleteStudent();

                    case 6 -> showSummary();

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

    private void addStudent() {
        String id = readLine("ID (like S001): ").toUpperCase();
        String name = readLine("Name: ");
        String course = readLine(
                "Course (" + String.join(", ", StudentService.COURSES) + "): "
        );
        int year = readInt("Year (1-4): ", 1, 4);
        int marks = readInt("Marks (0-100): ", 0, 100);

        service.add(new Student(id, name, course, year, marks));

        out.println("Saved " + id + ".");
    }

    private void searchStudent() {
        String text = readLine("Enter student name to search: ");

        List<Student> results = service.searchByName(text);

        out.println("Search results:");
        printList(results);
    }

    private void updateStudent() {
        String id = readLine("Enter student ID to update: ").toUpperCase();

        Student student = service.findById(id)
                .orElseThrow(() ->
                        new ValidationException("Student ID not found.")
                );

        out.println("Current record:");
        printList(List.of(student));

        String name = readLine("New name: ");
        String course = readLine(
                "New course (" + String.join(", ", StudentService.COURSES) + "): "
        );
        int year = readInt("New year (1-4): ", 1, 4);
        int marks = readInt("New marks (0-100): ", 0, 100);

        service.update(id, name, course, year, marks);

        out.println("Student updated successfully.");
    }

    private void deleteStudent() {
        String id = readLine("Enter student ID to delete: ").toUpperCase();

        Student student = service.findById(id)
                .orElseThrow(() ->
                        new ValidationException("Student ID not found.")
                );

        out.println("Student record:");
        printList(List.of(student));

        String confirmation = readLine("Are you sure? (y/n): ");

        if (confirmation.equalsIgnoreCase("y")) {
            service.delete(id);
            out.println("Student deleted successfully.");
        } else {
            out.println("Delete cancelled.");
        }
    }

    private void showSummary() {
        out.println();
        out.println("===== STUDENT SUMMARY =====");

        out.println("Total students: " + service.count());

        out.printf("Class average: %.2f%n", service.average());

        out.println();
        out.println("Top three students:");

        printList(service.topThree());
    }

    private void printList(List<Student> students) {
        if (students.isEmpty()) {
            out.println("No students.");
            return;
        }

        out.println(
                String.format(
                        "%-5s %-22s %-7s %s  %s",
                        "ID", "Name", "Course", "Y", "Marks"
                )
        );

        students.forEach(out::println);
    }

    int readInt(String prompt, int min, int max) {
        while (true) {
            String text = readLine(prompt);

            try {
                int value = Integer.parseInt(text);

                if (value >= min && value <= max) {
                    return value;
                }

            } catch (NumberFormatException ignored) {
                // Display the validation message below.
            }

            out.println(
                    "Please type a whole number from "
                            + min + " to " + max + "."
            );
        }
    }

    String readLine(String prompt) {
        out.print(prompt);

        if (!in.hasNextLine()) {
            throw new IllegalStateException("Input ended.");
        }

        return in.nextLine().trim();
    }
}
