import java.util.ArrayList;
import java.util.List;

/**
 * Provides the list of quiz questions.
 */
public class QuestionBank {

    public static List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
            "Which keyword is used to define a class in Java?",
            new String[]{"define", "class", "Class", "struct"},
            1
        ));

        questions.add(new Question(
            "What is the size of an int in Java?",
            new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"},
            1
        ));

        questions.add(new Question(
            "Which of the following is NOT a Java access modifier?",
            new String[]{"public", "private", "protected", "friend"},
            3
        ));

        questions.add(new Question(
            "Which Java class is used to read user input from the console?",
            new String[]{"BufferedReader", "Scanner", "InputStreamReader", "All of the above"},
            3
        ));

        questions.add(new Question(
            "What does OOP stand for?",
            new String[]{
                "Object Oriented Programming",
                "Open Operational Process",
                "Output Operational Procedure",
                "Object Oriented Process"
            },
            0
        ));

        return questions;
    }
}
