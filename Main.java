package edvyro.students;

import java.util.Scanner;

/** main() only starts the program. */
public class Main {
    public static void main(String[] args) {
        new ConsoleApp(new StudentService(), new Scanner(System.in), System.out).run();
    }
}
