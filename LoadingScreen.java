import javax.swing.*;
import java.awt.*;
import javax.swing.ImageIcon;

public class LoadingScreen extends JFrame 
{
    private JLabel loadingLabel;

    public LoadingScreen() {
        setTitle("Loading...");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setIconImage(Toolkit.getDefaultToolkit().getImage("Logo.png"));

        // Load the image for the background
        ImageIcon backgroundImage = new ImageIcon("loadingscreen.png");
        JLabel backgroundLabel = new JLabel(backgroundImage);
        add(backgroundLabel, BorderLayout.CENTER);
        backgroundLabel.setLayout(new BorderLayout());

        setSize(backgroundImage.getIconWidth(), backgroundImage.getIconHeight());
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public void setLoadingText(String text) {
     if (loadingLabel != null) {
        loadingLabel.setText(text);
        }
    }
}
