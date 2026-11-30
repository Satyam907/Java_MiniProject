package exception;

/**
 * Custom checked exception thrown when the student submits
 * an empty or blank name on the login screen.
 */
public class EmptyNameException extends Exception {

    public EmptyNameException() {
        super("Student name cannot be empty. Please enter your full name.");
    }

    public EmptyNameException(String message) {
        super(message);
    }
}
