package engine;

import model.MCQQuestion;
import model.Question;
import model.TrueFalseQuestion;

import java.util.ArrayList;
import java.util.List;

/**
 * QuestionBank – hardcoded repository of exam questions.
 * Mix of MCQ and True/False questions covering Java and General Knowledge.
 */
public class QuestionBank {

    public static List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        // ── MCQ Questions ─────────────────────────────────────────────────────

        questions.add(new MCQQuestion(
            "1. Which keyword is used to define a class in Java?",
            new String[]{"define", "class", "Class", "struct"},
            "B", 2));

        questions.add(new MCQQuestion(
            "2. What is the size of an int in Java?",
            new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"},
            "B", 2));

        questions.add(new MCQQuestion(
            "3. Which of the following is NOT a Java access modifier?",
            new String[]{"public", "private", "protected", "friend"},
            "D", 2));

        questions.add(new MCQQuestion(
            "4. Which Java class is used to read user input from the console?",
            new String[]{"BufferedReader", "Scanner", "InputStreamReader", "All of the above"},
            "D", 2));

        questions.add(new MCQQuestion(
            "5. What does OOP stand for?",
            new String[]{"Object Oriented Programming", "Open Operational Process",
                         "Output Operational Procedure", "Object Oriented Process"},
            "A", 2));

        questions.add(new MCQQuestion(
            "6. Which concept allows one class to inherit from another?",
            new String[]{"Polymorphism", "Encapsulation", "Inheritance", "Abstraction"},
            "C", 2));

        questions.add(new MCQQuestion(
            "7. What is the default value of a boolean variable in Java?",
            new String[]{"true", "false", "0", "null"},
            "B", 2));

        questions.add(new MCQQuestion(
            "8. Which method is the entry point of a Java application?",
            new String[]{"start()", "init()", "main()", "run()"},
            "C", 2));

        questions.add(new MCQQuestion(
            "9. Which of the following is used to handle exceptions in Java?",
            new String[]{"try-catch", "if-else", "switch-case", "for-loop"},
            "A", 2));

        questions.add(new MCQQuestion(
            "10. What does JVM stand for?",
            new String[]{"Java Very Machine", "Java Virtual Machine",
                         "Java Variable Manager", "Java Void Method"},
            "B", 2));

        // ── True / False Questions ────────────────────────────────────────────

        questions.add(new TrueFalseQuestion(
            "11. Java is a platform-independent language.", true, 2));

        questions.add(new TrueFalseQuestion(
            "12. The 'final' keyword in Java can be applied to variables, methods, and classes.", true, 2));

        questions.add(new TrueFalseQuestion(
            "13. Java supports multiple inheritance through classes.", false, 2));

        questions.add(new TrueFalseQuestion(
            "14. An interface in Java can have a constructor.", false, 2));

        questions.add(new TrueFalseQuestion(
            "15. The 'this' keyword refers to the current object instance.", true, 2));

        return questions;
    }
}
