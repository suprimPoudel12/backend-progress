import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class FirstSwingApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Hello swing");
            frame.setSize(320, 150);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setLocationRelativeTo(null);

            JPanel panel = new JPanel();

            JLabel label = new JLabel("Welcome to third unit");
            JButton button = new JButton("Click Me");

            panel.add(label);
            panel.add(button);
            frame.add(panel);
            frame.setVisible(true);

        });
    }
}