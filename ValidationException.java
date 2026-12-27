package edvyro.students;

/** Thrown when input breaks a rule. The message is shown to the user, so write it for a person. */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
