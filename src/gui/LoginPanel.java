package gui;

import exception.EmptyNameException;
import model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

/**
 * Login screen – student enters their name and clicks "Start Exam".
 * Demonstrates exception handling for EmptyNameException.
 */
public class LoginPanel extends JPanel {

    private final JTextField nameField;
    private final JButton startButton;

    // Callback supplied by MainFrame
    private ActionListener onStart;

    public LoginPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(13, 17, 30));

        // ── Centre card ──────────────────────────────────────
        JPanel card = new RoundedPanel(30, new Color(22, 28, 48));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(50, 60, 50, 60));

        // Logo / icon label
        JLabel iconLabel = new JLabel("📝", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 56));
        iconLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Online Examination System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(255, 255, 255));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Subtitle
        JLabel subLabel = new JLabel("Java Mini Project");
        subLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subLabel.setForeground(new Color(130, 140, 170));
        subLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Divider
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(50, 60, 90));
        sep.setMaximumSize(new Dimension(400, 1));

        // Name label
        JLabel nameLabel = new JLabel("Enter Your Full Name");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        nameLabel.setForeground(new Color(170, 180, 210));
        nameLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Name input
        nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        nameField.setForeground(Color.WHITE);
        nameField.setBackground(new Color(30, 38, 65));
        nameField.setCaretColor(new Color(100, 149, 237));
        nameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 75, 120), 2),
            new EmptyBorder(10, 15, 10, 15)));
        nameField.setMaximumSize(new Dimension(380, 48));
        nameField.setAlignmentX(CENTER_ALIGNMENT);

        // Start button
        startButton = new GradientButton("🚀  Start Exam",
            new Color(99, 102, 241), new Color(139, 92, 246));
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        startButton.setForeground(Color.WHITE);
        startButton.setMaximumSize(new Dimension(380, 48));
        startButton.setAlignmentX(CENTER_ALIGNMENT);
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Info label
        JLabel infoLabel = new JLabel("15 Questions  •  30 Marks  •  10 Minutes");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(100, 110, 150));
        infoLabel.setAlignmentX(CENTER_ALIGNMENT);

        // ── Assemble card ────────────────────────────────────
        card.add(iconLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(subLabel);
        card.add(Box.createVerticalStrut(28));
        card.add(sep);
        card.add(Box.createVerticalStrut(28));
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(nameField);
        card.add(Box.createVerticalStrut(20));
        card.add(startButton);
        card.add(Box.createVerticalStrut(20));
        card.add(infoLabel);

        // ── Wire button ──────────────────────────────────────
        startButton.addActionListener(e -> handleStart());
        // Allow Enter key to start
        nameField.addActionListener(e -> handleStart());

        add(card);
    }

    private void handleStart() {
        try {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                throw new EmptyNameException();
            }
            if (onStart != null) {
                onStart.actionPerformed(
                    new java.awt.event.ActionEvent(new Student(name), 0, name));
            }
        } catch (EmptyNameException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Invalid Input",
                JOptionPane.WARNING_MESSAGE);
            nameField.requestFocus();
        }
    }

    /** MainFrame registers its callback here. */
    public void setOnStart(ActionListener listener) {
        this.onStart = listener;
    }

    public String getStudentName() {
        return nameField.getText().trim();
    }

    // ── Inner helper panels ──────────────────────────────────

    /** Rounded-corner JPanel. */
    static class RoundedPanel extends JPanel {
        private final int arc;
        private final Color bg;

        RoundedPanel(int arc, Color bg) {
            this.arc = arc;
            this.bg  = bg;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), arc, arc));
            super.paintComponent(g);
            g2.dispose();
        }
    }

    /** Button with a horizontal gradient fill. */
    static class GradientButton extends JButton {
        private final Color c1, c2;

        GradientButton(String text, Color c1, Color c2) {
            super(text);
            this.c1 = c1;
            this.c2 = c2;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
            g2.setPaint(gp);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 14, 14));
            super.paintComponent(g);
            g2.dispose();
        }
    }
}
