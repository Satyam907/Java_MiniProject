import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Main application window using CardLayout to switch between
 * Welcome, Quiz, and Result screens.
 */
public class QuizFrame extends JFrame {

    private static final String SCREEN_WELCOME = "WELCOME";
    private static final String SCREEN_QUIZ    = "QUIZ";
    private static final String SCREEN_RESULT  = "RESULT";

    // Simple light color palette
    private static final Color BG_COLOR      = new Color(245, 247, 250);
    private static final Color CARD_COLOR    = Color.WHITE;
    private static final Color BORDER_COLOR  = new Color(220, 226, 235);
    private static final Color PRIMARY_COLOR = new Color(37, 99, 235);
    private static final Color TEXT_COLOR    = new Color(30, 41, 59);
    private static final Color MUTED_COLOR   = new Color(100, 116, 139);
    private static final Color PASS_COLOR    = new Color(22, 163, 74);
    private static final Color FAIL_COLOR    = new Color(220, 38, 38);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    // Quiz data and state
    private List<Question> questions;
    private int[] userAnswers;
    private int currentIndex;
    private String studentName;

    // Welcome screen components
    private JTextField nameField;

    // Quiz screen components
    private JLabel studentInfoLabel;
    private JLabel progressLabel;
    private JTextArea questionArea;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;

    // Result screen components
    private JLabel resultNameLabel;
    private JLabel resultScoreLabel;
    private JLabel resultStatusLabel;
    private JTextArea reviewArea;

    public QuizFrame() {
        super("Online Quiz System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 480);
        setMinimumSize(new Dimension(540, 420));
        setLocationRelativeTo(null);

        questions = QuestionBank.getQuestions();

        mainPanel.add(createWelcomePanel(), SCREEN_WELCOME);
        mainPanel.add(createQuizPanel(), SCREEN_QUIZ);
        mainPanel.add(createResultPanel(), SCREEN_RESULT);

        add(mainPanel);
        cardLayout.show(mainPanel, SCREEN_WELCOME);
    }

    // ---------------------------------------------------------
    // 1. Welcome Screen
    // ---------------------------------------------------------
    private JPanel createWelcomePanel() {
        JPanel wrapper = createScreenWrapper(45, 65);
        JPanel card = createCardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Online Quiz System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setMaximumSize(new Dimension(420, 36));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Java Mini Project  |  " + questions.size() + " Questions", SwingConstants.CENTER);
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subLabel.setForeground(MUTED_COLOR);
        subLabel.setMaximumSize(new Dimension(420, 24));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel namePrompt = new JLabel("Enter Your Name", SwingConstants.CENTER);
        namePrompt.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        namePrompt.setForeground(TEXT_COLOR);
        namePrompt.setMaximumSize(new Dimension(420, 24));
        namePrompt.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameField.setMaximumSize(new Dimension(300, 38));
        nameField.setPreferredSize(new Dimension(300, 38));
        nameField.setBorder(createInputBorder());
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.addActionListener(e -> startQuiz());

        JButton startButton = new JButton("Start Quiz");
        stylePrimaryButton(startButton);
        startButton.setMaximumSize(new Dimension(300, 40));
        startButton.setPreferredSize(new Dimension(300, 40));
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.addActionListener(e -> startQuiz());

        card.add(Box.createVerticalGlue());
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(subLabel);
        card.add(Box.createVerticalStrut(28));
        card.add(namePrompt);
        card.add(Box.createVerticalStrut(8));
        card.add(nameField);
        card.add(Box.createVerticalStrut(16));
        card.add(startButton);
        card.add(Box.createVerticalGlue());

        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    // ---------------------------------------------------------
    // 2. Quiz Screen
    // ---------------------------------------------------------
    private JPanel createQuizPanel() {
        JPanel wrapper = createScreenWrapper(28, 36);
        JPanel card = createCardPanel();
        card.setLayout(new BorderLayout(0, 16));

        // Top section: student info + progress + question text
        JPanel headerRow = new JPanel(new GridLayout(1, 2, 12, 0));
        headerRow.setOpaque(false);

        studentInfoLabel = new JLabel("Student: -");
        studentInfoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        studentInfoLabel.setForeground(MUTED_COLOR);

        progressLabel = new JLabel("Question 1 of 5", SwingConstants.RIGHT);
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        progressLabel.setForeground(PRIMARY_COLOR);
        progressLabel.setBorder(new EmptyBorder(0, 0, 0, 6));

        headerRow.add(studentInfoLabel);
        headerRow.add(progressLabel);

        questionArea = new JTextArea();
        questionArea.setFont(new Font("Segoe UI", Font.BOLD, 16));
        questionArea.setForeground(TEXT_COLOR);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setEditable(false);
        questionArea.setFocusable(false);
        questionArea.setOpaque(false);
        questionArea.setBorder(new EmptyBorder(10, 0, 4, 0));

        JPanel topSection = new JPanel(new BorderLayout(0, 8));
        topSection.setOpaque(false);
        topSection.add(headerRow, BorderLayout.NORTH);
        topSection.add(questionArea, BorderLayout.CENTER);

        // Center section: 4 radio button options
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 0, 10));
        optionsPanel.setOpaque(false);

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        Border optionBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(8, 12, 8, 12)
        );

        for (int i = 0; i < 4; i++) {
            JRadioButton rb = new JRadioButton();
            rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            rb.setForeground(TEXT_COLOR);
            rb.setBackground(new Color(248, 250, 252));
            rb.setOpaque(true);
            rb.setFocusPainted(false);
            rb.setBorderPainted(true);
            rb.setBorder(optionBorder);
            rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            optionButtons[i] = rb;
            optionGroup.add(rb);
            optionsPanel.add(rb);
        }

        // Bottom section: Next / Submit button
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);

        nextButton = new JButton("Next");
        stylePrimaryButton(nextButton);
        nextButton.addActionListener(e -> handleNext());
        footer.add(nextButton);

        card.add(topSection, BorderLayout.NORTH);
        card.add(optionsPanel, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);

        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    // ---------------------------------------------------------
    // 3. Result Screen
    // ---------------------------------------------------------
    private JPanel createResultPanel() {
        JPanel wrapper = createScreenWrapper(28, 36);
        JPanel card = createCardPanel();
        card.setLayout(new BorderLayout(0, 14));

        JPanel summaryPanel = new JPanel(new GridLayout(4, 1, 0, 4));
        summaryPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Quiz Result");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(TEXT_COLOR);

        resultNameLabel = new JLabel("Student: -");
        resultNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resultNameLabel.setForeground(MUTED_COLOR);

        resultScoreLabel = new JLabel("Score: 0 / 0");
        resultScoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
        resultScoreLabel.setForeground(TEXT_COLOR);

        resultStatusLabel = new JLabel("Status: -");
        resultStatusLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));

        summaryPanel.add(titleLabel);
        summaryPanel.add(resultNameLabel);
        summaryPanel.add(resultScoreLabel);
        summaryPanel.add(resultStatusLabel);

        reviewArea = new JTextArea();
        reviewArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        reviewArea.setForeground(TEXT_COLOR);
        reviewArea.setBackground(new Color(248, 250, 252));
        reviewArea.setEditable(false);
        reviewArea.setLineWrap(true);
        reviewArea.setWrapStyleWord(true);
        reviewArea.setBorder(new EmptyBorder(10, 12, 10, 12));

        JScrollPane scrollPane = new JScrollPane(reviewArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        footer.setOpaque(false);

        JButton retakeButton = new JButton("Retake Quiz");
        stylePrimaryButton(retakeButton);
        retakeButton.addActionListener(e -> resetToWelcome());
        footer.add(retakeButton);

        card.add(summaryPanel, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(footer, BorderLayout.SOUTH);

        wrapper.add(card, BorderLayout.CENTER);
        return wrapper;
    }

    // ---------------------------------------------------------
    // Quiz Logic
    // ---------------------------------------------------------
    private void startQuiz() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter your name before starting.",
                "Name Required",
                JOptionPane.WARNING_MESSAGE
            );
            nameField.requestFocus();
            return;
        }
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        studentName = name;
        currentIndex = 0;
        userAnswers = new int[questions.size()];
        studentInfoLabel.setText("Student: " + studentName);

        loadQuestion();
        cardLayout.show(mainPanel, SCREEN_QUIZ);
    }

    private void loadQuestion() {
        Question q = questions.get(currentIndex);
        progressLabel.setText("Question " + (currentIndex + 1) + " of " + questions.size());
        questionArea.setText((currentIndex + 1) + ". " + q.getQuestionText());

        optionGroup.clearSelection();
        String[] opts = q.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(opts[i]);
        }

        boolean isLast = (currentIndex == questions.size() - 1);
        nextButton.setText(isLast ? "Submit Quiz" : "Next");
    }

    private void handleNext() {
        int selected = getSelectedOptionIndex();
        if (selected == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Please select an option to continue.",
                "Answer Required",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        userAnswers[currentIndex] = selected;

        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            loadQuestion();
        } else {
            showResults();
        }
    }

    private int getSelectedOptionIndex() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                return i;
            }
        }
        return -1;
    }

    private void showResults() {
        int score = 0;
        StringBuilder review = new StringBuilder();

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int chosen = userAnswers[i];
            boolean correct = q.isCorrect(chosen);
            if (correct) {
                score++;
            }

            review.append("Q").append(i + 1).append(": ");
            if (correct) {
                review.append("Correct (").append(q.getCorrectAnswer()).append(")");
            } else {
                String userText = q.getOptions()[chosen];
                review.append("Wrong  |  Your answer: ").append(userText)
                      .append("  |  Correct: ").append(q.getCorrectAnswer());
            }
            review.append("\n");
        }

        int total = questions.size();
        int percent = (int) Math.round((score * 100.0) / total);
        boolean passed = percent >= 40;

        resultNameLabel.setText("Student: " + studentName);
        resultScoreLabel.setText("Score: " + score + " / " + total + "  (" + percent + "%)");
        resultStatusLabel.setText(passed ? "Status: PASSED" : "Status: FAILED");
        resultStatusLabel.setForeground(passed ? PASS_COLOR : FAIL_COLOR);

        reviewArea.setText(review.toString().trim());
        reviewArea.setCaretPosition(0);

        cardLayout.show(mainPanel, SCREEN_RESULT);
    }

    private void resetToWelcome() {
        nameField.setText("");
        cardLayout.show(mainPanel, SCREEN_WELCOME);
        nameField.requestFocus();
    }

    // ---------------------------------------------------------
    // UI Styling Helpers
    // ---------------------------------------------------------
    private JPanel createScreenWrapper(int vPad, int hPad) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(vPad, hPad, vPad, hPad));
        return panel;
    }

    private JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(24, 28, 24, 28)
        ));
        return card;
    }

    private Border createInputBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(6, 10, 6, 10)
        );
    }

    private void stylePrimaryButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 22, 10, 22));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
