/**
 * Represents a single multiple-choice question.
 */
public class Question {

    private final String questionText;
    private final String[] options;
    private final int correctIndex;

    public Question(String questionText, String[] options, int correctIndex) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("Each question must have 4 options.");
        }
        if (correctIndex < 0 || correctIndex >= options.length) {
            throw new IllegalArgumentException("Correct index must be between 0 and 3.");
        }
        this.questionText = questionText;
        this.options = options.clone();
        this.correctIndex = correctIndex;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getCorrectAnswer() {
        return options[correctIndex];
    }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctIndex;
    }
}
