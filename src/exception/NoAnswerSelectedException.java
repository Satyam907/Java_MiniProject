package exception;

/**
 * Custom checked exception thrown when the student tries to
 * proceed to the next question without selecting any answer.
 */
public class NoAnswerSelectedException extends Exception {

    public NoAnswerSelectedException() {
        super("Please select an answer before proceeding.");
    }

    public NoAnswerSelectedException(String message) {
        super(message);
    }
}
