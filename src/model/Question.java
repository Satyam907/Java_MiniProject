package model;

/**
 * Abstract base class representing a generic exam question.
 * Demonstrates abstraction and polymorphism.
 */
public abstract class Question {

    private final String questionText;
    private final int marks;
    protected String userAnswer; // set by GUI

    public Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
        this.userAnswer = null;
    }

    // ── Getters ──────────────────────────────────────────────
    public String getQuestionText() { return questionText; }
    public int getMarks()           { return marks; }
    public String getUserAnswer()   { return userAnswer; }

    // ── Setters ──────────────────────────────────────────────
    public void setUserAnswer(String answer) { this.userAnswer = answer; }

    /**
     * Evaluates the user's selected answer against the correct answer.
     * Polymorphic: each subclass provides its own evaluation logic.
     *
     * @return marks earned (0 or full marks for this question)
     */
    public abstract int evaluate();

    /**
     * Returns the correct answer string (for result review).
     */
    public abstract String getCorrectAnswer();

    /**
     * Returns the type label of this question (MCQ / True-False).
     */
    public abstract String getType();
}
