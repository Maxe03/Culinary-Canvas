import javax.swing.*;
import java.awt.*;

public class RecipePictureFrame extends JPanel {

    public RecipePictureFrame(String dishName, String ingredients, String category) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.decode("#34261a"), 2));

        // Add JLabels or other components to display recipe information and picture

        JLabel nameLabel = new JLabel(dishName);
        nameLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        nameLabel.setForeground(Color.decode("#34261a"));
        add(nameLabel, BorderLayout.NORTH);

        JTextArea infoTextArea = new JTextArea("Ingredients:\n" + ingredients + "\nCategory: " + category);
        infoTextArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        infoTextArea.setForeground(Color.BLACK);
        infoTextArea.setBackground(Color.decode("#f2eadc"));
        infoTextArea.setEditable(false);
        add(infoTextArea, BorderLayout.CENTER);

        // Add an image JLabel or other component for the recipe picture
        // Note: Ensure that the image path is correct and the images are accessible.

        // Example: JLabel imageLabel = new JLabel(new ImageIcon("path/to/recipe_image.jpg"));
        // add(imageLabel, BorderLayout.CENTER);
    }
}