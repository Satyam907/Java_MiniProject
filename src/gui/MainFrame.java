package gui;

import engine.ExamEngine;
import model.Student;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame – the application window.
 * Uses CardLayout to switch between Login → Exam → Result screens.
 * Coordinates data flow between panels.
 */
public class MainFrame extends JFrame {

    private static final String CARD_LOGIN  = "LOGIN";
    private static final String CARD_EXAM   = "EXAM";
    private static final String CARD_RESULT = "RESULT";

    private final CardLayout cardLayout;
    private final JPanel     cardPanel;

    private final LoginPanel  loginPanel;
    private       ExamPanel   examPanel;
    private       ResultPanel resultPanel;

    private ExamEngine engine;

    public MainFrame() {
        super("Online Examination System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 640);
        setMinimumSize(new Dimension(800, 580));
        setLocationRelativeTo(null);
        setResizable(true);

        cardLayout = new CardLayout();
        cardPanel  = new JPanel(cardLayout);

        // ── Login ──────────────────────────────────────────────
        loginPanel = new LoginPanel();
        loginPanel.setOnStart(e -> {
            String name = loginPanel.getStudentName();
            startNewExam(name);
        });

        cardPanel.add(loginPanel, CARD_LOGIN);

        add(cardPanel);
        cardLayout.show(cardPanel, CARD_LOGIN);
    }

    // ─────────────────────────────────────────────────────────
    // Screen transitions
    // ─────────────────────────────────────────────────────────
    private void startNewExam(String studentName) {
        engine    = new ExamEngine();
        Student s = new Student(studentName);

        // Build fresh exam panel each time (resets state)
        examPanel = new ExamPanel(engine);
        examPanel.setOnSubmit(e -> {
            Student finishedStudent = (Student) e.getSource();
            showResult(finishedStudent);
        });

        cardPanel.add(examPanel, CARD_EXAM);
        cardLayout.show(cardPanel, CARD_EXAM);
        cardPanel.revalidate();

        examPanel.startExam(s);
    }

    private void showResult(Student student) {
        resultPanel = new ResultPanel();
        resultPanel.setOnRetake(() -> {
            cardPanel.remove(examPanel);
            cardPanel.remove(resultPanel);
            cardLayout.show(cardPanel, CARD_LOGIN);
        });
        resultPanel.showResult(student, engine);

        cardPanel.add(resultPanel, CARD_RESULT);
        cardLayout.show(cardPanel, CARD_RESULT);
        cardPanel.revalidate();
    }
}
