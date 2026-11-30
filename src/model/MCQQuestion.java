package model;

/**
 * Multiple Choice Question with four options and one correct answer.
 * Demonstrates inheritance from Question and method overriding (polymorphism).
 */
public class MCQQuestion extends Question {

    private final String[] options;      // exactly 4 options: A, B, C, D
    private final String correctOption;  // "A", "B", "C", or "D"

    /**
     * @param questionText  the question prompt
     * @param options       array of exactly 4 option strings
     * @param correctOption the letter of the correct option ("A"/"B"/"C"/"D")
     * @param marks         marks awarded for a correct answer
     */
    public MCQQuestion(String questionText, String[] options,
                       String correctOption, int marks) {
        super(questionText, marks);
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("MCQ must have exactly 4 options.");
        }
        this.options = options.clone();
        this.correctOption = correctOption.toUpperCase();
    }

    // ── Getters ──────────────────────────────────────────────
    public String[] getOptions()     { return options.clone(); }
    public String getCorrectOption() { return correctOption; }

    /** Returns the full text of the correct option (e.g., "B. Paris"). */
    @Override
    public String getCorrectAnswer() {
        int idx = correctOption.charAt(0) - 'A';
        return correctOption + ". " + options[idx];
    }

    @Override
    public String getType() { return "MCQ"; }

    /**
     * Evaluates by comparing the user's selected option letter with the correct one.
     * Case-insensitive comparison.
     */
    @Override
    public int evaluate() {
        if (userAnswer == null) return 0;
        return userAnswer.trim().equalsIgnoreCase(correctOption) ? getMarks() : 0;
    }
}
