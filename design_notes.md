# Design notes

```
Main ──starts──> ConsoleApp ──calls──> StudentService ──holds──> Student (many)
                 (Scanner, printing)   (rules, no printing)       (data only)
```

- **Student**: data only. No Scanner, no rules.
- **StudentService**: all the rules in one `validate` method; throws `ValidationException` with a message a person can read.
- **ConsoleApp**: asks, reads, calls the service, prints. Catches `ValidationException` and shows the message.
- **Main**: one line.

Why: the service can be tested without typing anything (see SelfCheck.java), and a web or Android screen could reuse it later.

## Optional extension: sorting
Add menu items "Sort by name" and "Sort by marks" using a `Comparator`:
`Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER)` and
`Comparator.comparingInt(Student::getMarks).reversed()`.
