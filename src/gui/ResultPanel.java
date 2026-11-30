package gui;

import engine.ExamEngine;
import model.Question;
import model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * ResultPanel – shown after exam submission.
 * Displays:
 *   - Student name and score
 *   - Grade and pass/fail status
 *   - Animated score gauge
 *   - Full answer review table
 */
public class ResultPanel extends JPanel {

    private static final Color BG       = new Color(13, 17, 30);
    private static final Color CARD     = new Color(22, 28, 48);
    private static final Color TEXT     = new Color(240, 242, 255);
    private static final Color SUB      = new Color(130, 140, 170);
    private static final Color PASS_CLR = new Color(34, 197, 94);
    private static final Color FAIL_CLR = new Color(239, 68, 68);
    private static final Color ACCENT   = new Color(99, 102, 241);

    private JLabel nameLabel, scoreLabel, gradeLabel, statusLabel, percentLabel;
    private ScoreCircle scoreCircle;
    private JTable reviewTable;
    private DefaultTableModel tableModel;
    private JButton retakeButton;

    private Runnable onRetake;

    public ResultPanel() {
        setLayout(new BorderLayout(0, 0));
        setBackground(BG);
        buildUI();
    }

    private void buildUI() {
        add(buildHeader(),   BorderLayout.NORTH);
        add(buildCenter(),   BorderLayout.CENTER);
        add(buildFooter(),   BorderLayout.SOUTH);
    }

    // ── Header ───────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel h = new JPanel();
        h.setBackground(new Color(18, 22, 40));
        h.setBorder(new EmptyBorder(18, 28, 18, 28));
        JLabel lbl = new JLabel("🏆  Exam Results");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lbl.setForeground(TEXT);
        h.add(lbl);
        return h;
    }

    // ── Centre: score card + review table ────────────────────
    private JPanel buildCenter() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 24));
        wrapper.setBackground(BG);
        wrapper.setBorder(new EmptyBorder(24, 32, 10, 32));

        // Score summary card (top)
        JPanel summaryCard = new LoginPanel.RoundedPanel(24, CARD);
        summaryCard.setLayout(new GridBagLayout());
        summaryCard.setBorder(new EmptyBorder(28, 36, 28, 36));
        summaryCard.setPreferredSize(new Dimension(760, 200));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 20, 0, 20);

        // Animated score circle
        scoreCircle = new ScoreCircle();
        scoreCircle.setPreferredSize(new Dimension(130, 130));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridheight = 4;
        summaryCard.add(scoreCircle, gbc);

        gbc.gridheight = 1; gbc.anchor = GridBagConstraints.WEST;

        // Student name
        nameLabel = styledLabel("Student Name", new Font("Segoe UI", Font.PLAIN, 13), SUB);
        gbc.gridx = 1; gbc.gridy = 0; summaryCard.add(nameLabel, gbc);

        // Score
        scoreLabel = styledLabel("0 / 0", new Font("Segoe UI", Font.BOLD, 28), TEXT);
        gbc.gridy = 1; summaryCard.add(scoreLabel, gbc);

        // Grade
        gradeLabel = styledLabel("Grade: --", new Font("Segoe UI", Font.BOLD, 15), ACCENT);
        gbc.gridy = 2; summaryCard.add(gradeLabel, gbc);

        // Status
        statusLabel = styledLabel("--", new Font("Segoe UI", Font.BOLD, 14), TEXT);
        gbc.gridy = 3; summaryCard.add(statusLabel, gbc);

        // Percent (right side)
        percentLabel = styledLabel("0%", new Font("Segoe UI", Font.BOLD, 36), ACCENT);
        percentLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        gbc.gridx = 2; gbc.gridy = 0; gbc.gridheight = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        summaryCard.add(percentLabel, gbc);

        // Review table (bottom)
        String[] cols = {"#", "Type", "Question", "Your Answer", "Correct Answer", "Marks"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        reviewTable = new JTable(tableModel);
        styleTable(reviewTable);

        JScrollPane scroll = new JScrollPane(reviewTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(40, 50, 90), 1));
        scroll.getViewport().setBackground(new Color(18, 24, 44));

        wrapper.add(summaryCard, BorderLayout.NORTH);
        wrapper.add(scroll,      BorderLayout.CENTER);
        return wrapper;
    }

    // ── Footer ───────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 16));
        footer.setBackground(new Color(18, 22, 40));

        retakeButton = new LoginPanel.GradientButton("🔄  Retake Exam",
            ACCENT, new Color(139, 92, 246));
        retakeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        retakeButton.setForeground(Color.WHITE);
        retakeButton.setPreferredSize(new Dimension(190, 44));
        retakeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        retakeButton.addActionListener(e -> { if (onRetake != null) onRetake.run(); });

        footer.add(retakeButton);
        return footer;
    }

    // ── Populate result ───────────────────────────────────────
    public void showResult(Student student, ExamEngine engine) {
        nameLabel.setText("Student: " + student.getName());
        scoreLabel.setText(student.getScore() + " / " + student.getTotalMarks());
        gradeLabel.setText("Grade: " + student.getGrade());
        percentLabel.setText(String.format("%.0f%%", student.getPercentage()));
        scoreCircle.setPercent((float) student.getPercentage());

        boolean passed = student.isPassed();
        statusLabel.setText(passed ? "✅  PASSED" : "❌  FAILED");
        statusLabel.setForeground(passed ? PASS_CLR : FAIL_CLR);

        // Fill review table
        tableModel.setRowCount(0);
        int idx = 1;
        for (Question q : engine.getAllQuestions()) {
            String userAns   = q.getUserAnswer() == null ? "— (skipped)" : q.getUserAnswer();
            String correct   = q.getCorrectAnswer();
            boolean isCorrect = q.evaluate() > 0;
            String marksStr  = isCorrect ? "+" + q.getMarks() : "0";

            Object[] row = {idx++, q.getType(),
                truncate(q.getQuestionText(), 50),
                userAns, correct, marksStr};
            tableModel.addRow(row);
        }

        // Colour rows
        reviewTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSel, boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(table, value, isSel, hasFocus, row, col);
                Question q = engine.getAllQuestions().get(row);
                boolean ok = q.evaluate() > 0;
                setBackground(isSel
                    ? new Color(50, 55, 90)
                    : (ok ? new Color(20, 50, 35) : new Color(50, 20, 25)));
                setForeground(col == 5
                    ? (ok ? PASS_CLR : FAIL_CLR)
                    : new Color(220, 225, 245));
                setBorder(new EmptyBorder(6, 10, 6, 10));
                return this;
            }
        });
    }

    // ── Helpers ───────────────────────────────────────────────
    private JLabel styledLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(36);
        table.setBackground(new Color(18, 24, 44));
        table.setGridColor(new Color(40, 50, 80));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(new Color(55, 60, 100));

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(30);
        table.getColumnModel().getColumn(1).setPreferredWidth(70);
        table.getColumnModel().getColumn(2).setPreferredWidth(320);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(50);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(30, 38, 65));
        header.setForeground(new Color(170, 180, 220));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0,
            new Color(60, 75, 130)));
    }

    private String truncate(String s, int maxLen) {
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 1) + "…";
    }

    public void setOnRetake(Runnable r) { this.onRetake = r; }

    // ─────────────────────────────────────────────────────────
    // Animated score circle
    // ─────────────────────────────────────────────────────────
    static class ScoreCircle extends JPanel {
        private float percent = 0;
        private float displayPercent = 0;
        private Timer animTimer;

        ScoreCircle() {
            setOpaque(false);
        }

        void setPercent(float p) {
            this.percent = p;
            this.displayPercent = 0;
            if (animTimer != null) animTimer.stop();
            animTimer = new Timer(16, e -> {
                displayPercent += (percent - displayPercent) * 0.08f + 0.3f;
                if (displayPercent >= percent) { displayPercent = percent; ((Timer)e.getSource()).stop(); }
                repaint();
            });
            animTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int d = Math.min(w, h) - 10;
            int x = (w - d) / 2, y = (h - d) / 2;

            // Background arc
            g2.setStroke(new BasicStroke(10, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(40, 50, 80));
            g2.drawArc(x, y, d, d, 90, -360);

            // Score arc
            Color arcColor = displayPercent >= 40 ? PASS_CLR : FAIL_CLR;
            g2.setColor(arcColor);
            int sweep = (int) (displayPercent / 100f * 360);
            g2.drawArc(x, y, d, d, 90, -sweep);

            // Centre text
            g2.setFont(new Font("Segoe UI", Font.BOLD, 18));
            g2.setColor(Color.WHITE);
            String txt = (int) displayPercent + "%";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(txt, w / 2 - fm.stringWidth(txt) / 2,
                h / 2 + fm.getAscent() / 2 - 2);

            g2.dispose();
        }

        private static final Color PASS_CLR = new Color(34, 197, 94);
        private static final Color FAIL_CLR = new Color(239, 68, 68);
    }
}
