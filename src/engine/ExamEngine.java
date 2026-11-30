package engine;

import model.Question;
import model.Student;

import java.util.List;

/**
 * ExamEngine orchestrates the examination:
 *  – Holds the question list
 *  – Tracks the current question index
 *  – Evaluates all answers polymorphically and updates the Student score
 */
public class ExamEngine {

    private final List<Question> questions;
    private int currentIndex;
    private boolean examFinished;

    public ExamEngine() {
        this.questions    = QuestionBank.getQuestions();
        this.currentIndex = 0;
        this.examFinished = false;
    }

    // ── Navigation ────────────────────────────────────────────
    public Question getCurrentQuestion() {
        if (currentIndex < questions.size()) {
            return questions.get(currentIndex);
        }
        return null;
    }

    public boolean hasNext() {
        return currentIndex < questions.size() - 1;
    }

    public void moveToNext() {
        if (hasNext()) currentIndex++;
    }

    public int getCurrentIndex()   { return currentIndex; }
    public int getTotalQuestions() { return questions.size(); }
    public boolean isExamFinished(){ return examFinished; }
    public List<Question> getAllQuestions() { return questions; }

    // ── Evaluation (polymorphism) ─────────────────────────────
    /**
     * Iterates through ALL questions and calls evaluate() on each.
     * Polymorphism: MCQQuestion and TrueFalseQuestion each implement evaluate() differently.
     * Updates the Student object with the earned marks.
     *
     * @param student the student whose score will be updated
     */
    public void evaluateAll(Student student) {
        examFinished = true;
        for (Question q : questions) {
            int earned = q.evaluate();          // polymorphic call
            student.addTotalMarks(q.getMarks());
            student.addScore(earned);
            if (q.getUserAnswer() != null) {
                student.incrementAttempted();
            }
        }
    }
}
