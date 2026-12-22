import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class NestedLayoutDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Layout Manager Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));

            // 1. NORTH: Title label
            JLabel title = new JLabel("Member Login", SwingConstants.CENTER);
            title.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
            frame.add(title, BorderLayout.NORTH);

            // 2. CENTER: 2x2 grid for labels and text fields
            JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
            formPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
            formPanel.add(new JLabel("Username:"));
            formPanel.add(new JTextField(15));
            formPanel.add(new JLabel("Password:"));
            formPanel.add(new JPasswordField(15));
            frame.add(formPanel, BorderLayout.CENTER);

            // 3. SOUTH: Right-aligned buttons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
            buttonPanel.add(new JButton("Clear"));
            buttonPanel.add(new JButton("Login"));
            frame.add(buttonPanel, BorderLayout.SOUTH);

            frame.pack(); // Sizes the window to fit components' preferred sizes
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}