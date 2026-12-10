# Online Quiz System (Java Mini Project)

A simple, beginner-friendly Java Swing quiz application with 3 clean screens:
1. **Welcome Screen** – Enter your name to start.
2. **Quiz Screen** – Answer 5 Java multiple-choice questions one by one.
3. **Result Screen** – View your score, percentage, pass/fail status, and answer summary.

## Project Structure
- `src/Main.java` – Starts the application.
- `src/Question.java` – OOP class representing a multiple-choice question.
- `src/QuestionBank.java` – Holds the list of 5 Java quiz questions.
- `src/QuizFrame.java` – Builds the Swing UI and handles quiz flow using `CardLayout`.

## How to Compile and Run
```powershell
javac -d out src\*.java
java -cp out Main
```
