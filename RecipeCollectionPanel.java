import java.util.ArrayList;
import javax.swing.border.EmptyBorder;
import javax.swing.border.Border;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.ArrayList;

public class RecipeCollectionPanel extends JPanel {
  private ArrayList<JButton> dishButtons;
  private JScrollPane scrollPane;
  private JPanel dishesPanel;
  private JLabel titleLabel;
  private DefaultTableModel model;
  private RecipeOrganizer recipeOrganizer;
  private DishData data;
  private UserGUI userGui;
   
   
  public RecipeCollectionPanel(DefaultTableModel model, RecipeOrganizer recipeOrganizer) {
    this.model = model;
    this.recipeOrganizer = recipeOrganizer;
    initializePanel();
    loadDishButtonsFromFile("dishButtons.ser");
  }
   
  public RecipeCollectionPanel(DefaultTableModel model, UserGUI userGui) {
    this.model = model;
    this.userGui = userGui;
    initializePanel();
    loadDishButtonsFromFile("dishButtons.ser");
  }
  private void initializePanel() {
    setBackground(Color.decode("#ede2ce"));
    setLayout(new BorderLayout());

    dishButtons = new ArrayList<>();
    titleLabel = new JLabel("RECIPE COLLECTION");
    titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 45));
    titleLabel.setForeground(Color.decode("#34261a"));
    titleLabel.setHorizontalAlignment(JLabel.CENTER);
    add(titleLabel, BorderLayout.NORTH);

    dishesPanel = new JPanel(new GridLayout(0, 3, 10, 10));
    dishesPanel.setOpaque(false);

    scrollPane = new JScrollPane(dishesPanel);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setOpaque(false);
    scrollPane.getViewport().setOpaque(false);
    JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
    verticalScrollBar.setUnitIncrement(16);
    add(scrollPane, BorderLayout.CENTER);
  }

  public void saveDishButtonsToFile(String fileName, DefaultTableModel model) {
    List<DishData> dishDataList = new ArrayList<>();
    
    for (int i = 0; i < model.getRowCount(); i++) {
      String name = (String) model.getValueAt(i, 0);
      String ingredients = (String) model.getValueAt(i, 1);
      String procedure = (String) model.getValueAt(i, 2);
      String category = (String) model.getValueAt(i, 3);
      String iconPath = "dishicon.png";
      
      DishData data = new DishData(name, ingredients, procedure, category, iconPath);
      dishDataList.add(data);
    }
  
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
      oos.writeObject(dishDataList);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }


  public void loadDishButtonsFromFile(String fileName) {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
      List<DishData> dishDataList = (List<DishData>) ois.readObject();
      
      dishButtons.clear(); 
      dishesPanel.removeAll(); 
      
      for (DishData data : dishDataList) {
        JButton dishButton = createDishButton(data);
        dishButtons.add(dishButton);
        dishesPanel.add(dishButton);
      }
      
      dishesPanel.revalidate();
      dishesPanel.repaint();
      updateDishPanelUI();
    } catch (IOException | ClassNotFoundException e) {
      e.printStackTrace();
    }
  }
  
  private JButton createDishButton(DishData data) {
   
    ImageIcon icon = new ImageIcon(data.getIconPath() != null ? data.getIconPath() : "defaultIcon.png");
    JButton dishButton = new JButton(data.getName(), icon);
    dishButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
    dishButton.setForeground(Color.WHITE);
    dishButton.setBackground(Color.decode("#34261a"));
    dishButton.setFocusPainted(false);
    dishButton.setHorizontalAlignment(SwingConstants.CENTER);
    dishButton.setVerticalTextPosition(SwingConstants.BOTTOM);
    dishButton.setHorizontalTextPosition(SwingConstants.CENTER);
    Border emptyBorder = new EmptyBorder(10, 10, 10, 10);
    dishButton.setBorder(emptyBorder);
    
    dishButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {       
        String message = "Name: " + data.getName() +
                "\nIngredients: " + data.getIngredients() + 
                "\nProcedures: " + data.getProcedures() + 
                "\nCategory: " + data.getCategory();
        JOptionPane.showMessageDialog(null, message);
      }
    });
  
    return dishButton;
  }


  public void addDishButton(DishData data) {
    ImageIcon icon = new ImageIcon(data.getIconPath());
    JButton dishButton = new JButton(data.getName(), icon);
    dishButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
    dishButton.setForeground(Color.WHITE);
    dishButton.setBackground(Color.decode("#34261a"));
    dishButton.setFocusable(false);
    dishButton.setHorizontalAlignment(SwingConstants.CENTER);
    dishButton.setVerticalTextPosition(SwingConstants.BOTTOM);
    dishButton.setHorizontalTextPosition(SwingConstants.CENTER);
    Border emptyBorder = new EmptyBorder(10, 10, 10, 10);
    dishButton.setBorder(emptyBorder);
    
    dishButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        String message = "Name: " + data.getName() +
                "\nIngredients: " + data.getIngredients() +
                "\nProcedures: " + data.getProcedures() +
                "\nCategory: " + data.getCategory();
        JOptionPane.showMessageDialog(null, message);
      }
    });
  
    dishButtons.add(dishButton);
    dishesPanel.add(dishButton);
  
    SwingUtilities.invokeLater(new Runnable() {
      public void run() {
        dishesPanel.revalidate();
        dishesPanel.repaint();
      }
    });
    updateDishPanelUI();
  }

  private void updateDishPanelUI() {
    int buttonHeight = 100; 
    int totalHeightNeeded = dishButtons.size() * buttonHeight;
    dishesPanel.setPreferredSize(new Dimension(scrollPane.getWidth(), totalHeightNeeded));
    
    dishesPanel.revalidate();
    dishesPanel.repaint();
    scrollPane.revalidate();
    scrollPane.repaint();
  }
   
  public void updateDishButton(String oldDishName, String newDishName, String newIngredients, String newProcedures, String newCategory) {
    for (JButton button : dishButtons) {
      if (button.getText().equals(oldDishName)) {
        button.setText(newDishName); 
        for (ActionListener al : button.getActionListeners()) {
          button.removeActionListener(al);
        }
  
    
        button.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {       
            String message = "Name: " + newDishName +
                    "\nIngredients: " + newIngredients +
                    "\nProcedures: " + newProcedures +
                    "\nCategory: " + newCategory;
            JOptionPane.showMessageDialog(null, message);
          }
        });
        break;
      }
    }
    saveDishButtonsToFile("dishButtons.ser", model); 
    revalidate();
    repaint();
  }

   
  public void removeDishButton(String dishName) {
    for (JButton button : dishButtons) {
      if (button.getText().equals(dishName)) {
        dishButtons.remove(button);
        dishesPanel.remove(button); 
        saveDishButtonsToFile("dishButtons.ser", model);
        revalidate();
        repaint();
        updateDishPanelUI();
        break;
      }
    }
  }
}