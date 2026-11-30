package gui;

import engine.ExamEngine;
import exception.NoAnswerSelectedException;
import model.MCQQuestion;
import model.Question;
import model.Student;
import model.TrueFalseQuestion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

/**
 * ExamPanel – displays one question at a time with:
 *   - Timer countdown
 *   - Progress bar
 *   - MCQ radio buttons OR True/False buttons
 *   - Next / Submit navigation
 *
 * Demonstrates exception handling (NoAnswerSelectedException).
 */
public class ExamPanel extends JPanel {

    // ── Colours ──────────────────────────────────────────────
    private static final Color BG         = new Color(13, 17, 30);
    private static final Color CARD       = new Color(22, 28, 48);
    private static final Color ACCENT     = new Color(99, 102, 241);
    private static final Color TEXT_MAIN  = new Color(240, 242, 255);
    private static final Color TEXT_SUB   = new Color(130, 140, 170);
    private static final Color CORRECT    = new Color(34, 197, 94);
    private static final Color WRONG      = new Color(239, 68, 68);

    private static final int EXAM_DURATION_SECS = 600; // 10 minutes

    // ── State ────────────────────────────────────────────────
    private final ExamEngine  engine;
    private       Student     student;
    private       Timer       countdownTimer;
    private       int         secondsLeft;
    private       String      selectedAnswer;

    // ── Components ───────────────────────────────────────────
    private JLabel        timerLabel;
    private JLabel        progressLabel;
    private JProgressBar  progressBar;
    private JLabel        typeBadge;
    private JLabel        questionLabel;
    private JPanel        optionsPanel;
    private ButtonGroup   buttonGroup;
    private JButton       nextButton;
    private JButton       submitButton;

    // Callback to MainFrame when exam ends
    private ActionListener onSubmit;

    public ExamPanel(ExamEngine engine) {
        this.engine = engine;
        setLayout(new BorderLayout(0, 0));
        setBackground(BG);
        buildUI();
    }

    // ─────────────────────────────────────────────────────────
    // Build UI
    // ─────────────────────────────────────────────────────────
    private void buildUI() {
        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(18, 22, 40));
        header.setBorder(new EmptyBorder(18, 28, 18, 28));

        // Left: app title
        JLabel title = new JLabel("📋 Online Examination System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(TEXT_MAIN);

        // Right: timer
        timerLabel = new JLabel("⏱  10:00");
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        timerLabel.setForeground(new Color(100, 220, 160));

        header.add(title,      BorderLayout.WEST);
        header.add(timerLabel, BorderLayout.EAST);
        return header;
    }

    private JPanel buildCenter() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG);

        // ── Main card ────────────────────────────────────────
        JPanel card = new LoginPanel.RoundedPanel(24, CARD);
        card.setLayout(new BorderLayout(0, 20));
        card.setBorder(new EmptyBorder(32, 40, 32, 40));
        card.setPreferredSize(new Dimension(760, 440));

        // ── Progress row ─────────────────────────────────────
        JPanel progressRow = new JPanel(new BorderLayout(12, 0));
        progressRow.setOpaque(false);

        progressLabel = new JLabel("Question 1 of 15");
        progressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        progressLabel.setForeground(TEXT_SUB);

        typeBadge = new JLabel("MCQ");
        typeBadge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        typeBadge.setForeground(ACCENT);
        typeBadge.setHorizontalAlignment(SwingConstants.RIGHT);

        progressBar = new JProgressBar(0, engine.getTotalQuestions());
        progressBar.setValue(1);
        progressBar.setStringPainted(false);
        progressBar.setForeground(ACCENT);
        progressBar.setBackground(new Color(40, 48, 80));
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(0, 6));

        progressRow.add(progressLabel, BorderLayout.WEST);
        progressRow.add(typeBadge,     BorderLayout.EAST);

        JPanel progressSection = new JPanel(new BorderLayout(0, 8));
        progressSection.setOpaque(false);
        progressSection.add(progressRow,  BorderLayout.CENTER);
        progressSection.add(progressBar,  BorderLayout.SOUTH);

        // ── Question text ────────────────────────────────────
        questionLabel = new JLabel("<html><body style='width:650px'>"
            + "Question text will appear here</body></html>");
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        questionLabel.setForeground(TEXT_MAIN);
        questionLabel.setBorder(new EmptyBorder(10, 0, 10, 0));

        // ── Options panel ────────────────────────────────────
        optionsPanel = new JPanel();
        optionsPanel.setOpaque(false);
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));

        JPanel topSection = new JPanel(new BorderLayout(0, 16));
        topSection.setOpaque(false);
        topSection.add(progressSection, BorderLayout.NORTH);
        topSection.add(questionLabel,   BorderLayout.CENTER);

        card.add(topSection,    BorderLayout.NORTH);
        card.add(optionsPanel,  BorderLayout.CENTER);

        wrapper.add(card);
        return wrapper;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 16));
        footer.setBackground(new Color(18, 22, 40));
        footer.setBorder(new EmptyBorder(0, 28, 0, 28));

        nextButton = new LoginPanel.GradientButton("Next  →",
            ACCENT, new Color(139, 92, 246));
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setForeground(Color.WHITE);
        nextButton.setPreferredSize(new Dimension(150, 42));
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        submitButton = new LoginPanel.GradientButton("✔  Submit Exam",
            new Color(22, 160, 100), new Color(16, 185, 129));
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        submitButton.setForeground(Color.WHITE);
        submitButton.setPreferredSize(new Dimension(170, 42));
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitButton.setVisible(false);

        nextButton.addActionListener(e -> handleNext());
        submitButton.addActionListener(e -> handleSubmit());

        footer.add(nextButton);
        footer.add(submitButton);
        return footer;
    }

    // ─────────────────────────────────────────────────────────
    // Session management
    // ─────────────────────────────────────────────────────────
    public void startExam(Student student) {
        this.student       = student;
        this.secondsLeft   = EXAM_DURATION_SECS;
        this.selectedAnswer = null;
        startTimer();
        loadQuestion();
    }

    private void startTimer() {
        if (countdownTimer != null) countdownTimer.stop();
        countdownTimer = new Timer(1000, e -> {
            secondsLeft--;
            updateTimerLabel();
            if (secondsLeft <= 0) {
                countdownTimer.stop();
                JOptionPane.showMessageDialog(this,
                    "⏰ Time is up! Your exam will be submitted now.",
                    "Time Expired", JOptionPane.INFORMATION_MESSAGE);
                handleSubmit();
            }
        });
        countdownTimer.start();
    }

    private void updateTimerLabel() {
        int m = secondsLeft / 60, s = secondsLeft % 60;
        timerLabel.setText(String.format("⏱  %02d:%02d", m, s));
        // Turn red when < 2 minutes
        timerLabel.setForeground(secondsLeft < 120
            ? WRONG : new Color(100, 220, 160));
    }

    // ─────────────────────────────────────────────────────────
    // Question loading
    // ─────────────────────────────────────────────────────────
    private void loadQuestion() {
        Question q = engine.getCurrentQuestion();
        if (q == null) return;

        selectedAnswer = null;
        int idx   = engine.getCurrentIndex() + 1;
        int total = engine.getTotalQuestions();

        // Update progress
        progressLabel.setText("Question " + idx + " of " + total);
        progressBar.setValue(idx);
        typeBadge.setText(q.getType());
        typeBadge.setForeground(
            q.getType().equals("MCQ") ? ACCENT : new Color(251, 191, 36));

        // Update question text
        questionLabel.setText("<html><body style='width:650px; line-height:1.5'>"
            + q.getQuestionText() + "</body></html>");

        // Render options
        optionsPanel.removeAll();
        buttonGroup = new ButtonGroup();

        if (q instanceof MCQQuestion) {
            buildMCQOptions((MCQQuestion) q);
        } else if (q instanceof TrueFalseQuestion) {
            buildTrueFalseOptions();
        }

        // Show/hide buttons
        nextButton.setVisible(engine.hasNext());
        submitButton.setVisible(!engine.hasNext());

        optionsPanel.revalidate();
        optionsPanel.repaint();
    }

    private void buildMCQOptions(MCQQuestion q) {
        String[] labels = {"A", "B", "C", "D"};
        String[] opts   = q.getOptions();
        for (int i = 0; i < opts.length; i++) {
            JRadioButton rb = createOptionButton(labels[i] + ".  " + opts[i], labels[i]);
            optionsPanel.add(rb);
            optionsPanel.add(Box.createVerticalStrut(10));
            buttonGroup.add(rb);
        }
    }

    private void buildTrueFalseOptions() {
        JRadioButton trueBtn  = createOptionButton("True",  "True");
        JRadioButton falseBtn = createOptionButton("False", "False");
        optionsPanel.add(trueBtn);
        optionsPanel.add(Box.createVerticalStrut(10));
        optionsPanel.add(falseBtn);
        buttonGroup.add(trueBtn);
        buttonGroup.add(falseBtn);
    }

    private JRadioButton createOptionButton(String text, String value) {
        JRadioButton rb = new JRadioButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                // Draw styled option tile
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = isSelected()
                    ? new Color(60, 65, 120)
                    : new Color(30, 38, 65);
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                if (isSelected()) {
                    g2.setColor(ACCENT);
                    g2.setStroke(new BasicStroke(2f));
                    g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-2, getHeight()-2, 10, 10));
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        rb.setText(text);
        rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        rb.setForeground(TEXT_MAIN);
        rb.setOpaque(false);
        rb.setBorder(new EmptyBorder(10, 16, 10, 16));
        rb.setMaximumSize(new Dimension(680, 48));
        rb.setAlignmentX(LEFT_ALIGNMENT);
        rb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        rb.addActionListener(e -> selectedAnswer = value);
        return rb;
    }

    // ─────────────────────────────────────────────────────────
    // Navigation handlers
    // ─────────────────────────────────────────────────────────
    private void handleNext() {
        try {
            if (selectedAnswer == null) throw new NoAnswerSelectedException();
            engine.getCurrentQuestion().setUserAnswer(selectedAnswer);
            engine.moveToNext();
            loadQuestion();
        } catch (NoAnswerSelectedException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Answer Required",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleSubmit() {
        // Allow submit even without selecting last answer (unanswered = 0 marks)
        if (selectedAnswer != null) {
            engine.getCurrentQuestion().setUserAnswer(selectedAnswer);
        }

        if (countdownTimer != null) countdownTimer.stop();

        // Confirm submission
        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to submit the exam?",
            "Confirm Submission",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (choice != JOptionPane.YES_OPTION) {
            if (countdownTimer != null) countdownTimer.start();
            return;
        }

        // Evaluate all via polymorphism
        engine.evaluateAll(student);

        if (onSubmit != null) {
            onSubmit.actionPerformed(
                new ActionEvent(student, 0, "submit"));
        }
    }

    public void setOnSubmit(ActionListener listener) {
        this.onSubmit = listener;
    }
}
