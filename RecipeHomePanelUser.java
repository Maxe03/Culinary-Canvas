import java.awt.*;
import javax.swing.*;
import javax.swing.JScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class RecipeHomePanelUser extends JPanel {

    private ImageIcon bg, clearIcon, submitIcon;
    protected JTextArea txtIngredients;
    protected JTextField txtDishName;
    protected JScrollPane ingredientsScrollPane;
    protected JComboBox<String> comboBoxCategory;
    protected JButton btnClear, btnSubmit;

    public RecipeHomePanelUser() {
        bg = new ImageIcon("UserHome.png");
        setLayout(null);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

   
}
