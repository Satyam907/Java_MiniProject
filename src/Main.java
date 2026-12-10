import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for the Online Quiz System.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // Use default look and feel if setting fails
        }

        SwingUtilities.invokeLater(() -> {
            QuizFrame frame = new QuizFrame();
            frame.setVisible(true);
        });
    }
}
