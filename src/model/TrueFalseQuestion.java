package model;

/**
 * True / False question.
 * Demonstrates inheritance from Question and method overriding (polymorphism).
 */
public class TrueFalseQuestion extends Question {

    private final boolean correctAnswer; // true = "True", false = "False"

    /**
     * @param questionText  the statement to judge
     * @param correctAnswer true if the statement is True, false otherwise
     * @param marks         marks for a correct answer
     */
    public TrueFalseQuestion(String questionText, boolean correctAnswer, int marks) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrectAnswer() { return correctAnswer; }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer ? "True" : "False";
    }

    @Override
    public String getType() { return "True/False"; }

    /**
     * Evaluates by comparing the user's answer ("True"/"False") with the correct answer.
     */
    @Override
    public int evaluate() {
        if (userAnswer == null) return 0;
        boolean userBool = userAnswer.trim().equalsIgnoreCase("True");
        return (userBool == correctAnswer) ? getMarks() : 0;
    }
}
