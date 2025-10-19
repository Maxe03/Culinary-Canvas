import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;public class RecipeOrganizer extends JFrame implements ActionListener {

    // Declaration
	//FileIO
	private final String RECIPES = "recipe_data.txt";
	// Prompt statements
    private JLabel title;
    private JLabel dishName;
    private JLabel ingredients;
    private JLabel category;
    private JLabel procedure;

    // Inputs
    private JTextField txtDishName;
    private JTextArea txtIngredients, txtProcedures;
    private JComboBox<String> comboBoxCategory;
    private JScrollPane ingredientsScrollPane, proceduresScrollPane;
    
    //Menu Panel
    private JPanel mainPanel;
    private RecipeCollectionPanel collectionPanel;
    private RecipeInboxPanelAdmin inboxPanel;
    private ImageIcon home, dashBoard, inbox, exit;
    private JButton homeButton, dashButton, inboxButton, exitButton;


    // For results
    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnUpdate;
    private JButton btnClear;

    // Table
    private JTable table;
    private DefaultTableModel model;
    private JScrollPane pane;
    

    public RecipeOrganizer() 
    {
        title();
        MainPanel();
        CollectionPanel();
        InboxPanel();
        inputs();
        buttons();
        Table();
        add();
        addActionEvent();
        loadDataFromFile();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(new ImageIcon("LOGO.png").getImage());
        setLayout(null);
        setBounds(100, 200, 1000, 600);
        getContentPane().setBackground(Color.decode("#34261a"));
        getContentPane().add(homeButton);
        getContentPane().add(dashButton);
        getContentPane().add(mainPanel);   
        getContentPane().add(collectionPanel);      
        getContentPane().add(inboxPanel);   
        setLocationRelativeTo(null);
        setResizable(false);
        revalidate();
        repaint();
        collectionPanel.loadDishButtonsFromFile("dishButtons.ser");
        setVisible(true);
        
        setTitle("Culinary Canvas");
        
        
        
    }
    

    private void MainPanel() {
        // Set up the main panel
        mainPanel = new JPanel(null);
        mainPanel.setBackground(Color.decode("#ede2ce"));
        mainPanel.setBounds(100, 0, 1000, 600);
        

    }

    private void CollectionPanel() {
        // Set up the collection panel
         Object[] columns = {"Dish Name", "Ingredients", "Category"};
        model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);
        collectionPanel = new RecipeCollectionPanel(model, this);
        collectionPanel.setBounds(100, 0, 900, 600);
        collectionPanel.setVisible(false); 
    }
    
    public RecipeCollectionPanel getCollectionPanel() {
       return this.collectionPanel;
   }
    
    private void InboxPanel() {
        // Set up the Inbox Panel
        inboxPanel = new RecipeInboxPanelAdmin(this);
        inboxPanel.setBounds(100, 0, 1000, 600);
        inboxPanel.setVisible(false); 

    }
    
    
    

    public void title() {
        // Set title
        title = new JLabel("RECIPE ORGANIZER");
        title.setFont(new Font("Times New Roman", Font.BOLD, 46));
        title.setForeground(Color.decode("#34261a"));
        title.setBounds(300, 0, 600, 60);
        
    }

    public void inputs() {
        // Set dish name
        dishName = new JLabel("Dish Name:");
        dishName.setBounds(150, 90, 150, 30);
        dishName.setFont(new Font("Times New Roman", Font.BOLD, 18));
        dishName.setForeground(Color.decode("#34261a"));

        // Set the input of dish name
        txtDishName = new JTextField(60);
        txtDishName.setBounds(300, 90, 310, 30);
        txtDishName.setFont(new Font("Times New Roman", Font.BOLD, 18));
        txtDishName.setForeground(Color.BLACK);
        txtDishName.setBackground(Color.decode("#f2eadc"));

        // Set ingredients
        ingredients = new JLabel("Ingredients:");
        ingredients.setBounds(150, 140, 150, 30);
        ingredients.setFont(new Font("Times New Roman", Font.BOLD, 18));
        ingredients.setForeground(Color.decode("#34261a"));
         
        // Set the input of ingredients

        txtIngredients = new JTextArea();
        txtIngredients.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        txtIngredients.setForeground(Color.BLACK);
        txtIngredients.setBackground(Color.decode("#f2eadc"));
        txtIngredients.setLineWrap(true);
        txtIngredients.setWrapStyleWord(true);
        ingredientsScrollPane = new JScrollPane(txtIngredients);
        ingredientsScrollPane.setBounds(300, 140, 310, 100);
        txtIngredients.setEditable(true);
        
         // Set Procedures
        procedure = new JLabel("Procedures:");
        procedure.setBounds(150, 265, 150, 30);
        procedure.setFont(new Font("Times New Roman", Font.BOLD, 18));
        procedure.setForeground(Color.decode("#34261a"));
         
        // Set the input of procedures
        txtProcedures = new JTextArea();
        txtProcedures.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        txtProcedures.setForeground(Color.BLACK);
        txtProcedures.setBackground(Color.decode("#f2eadc"));
        txtProcedures.setLineWrap(true);
        txtProcedures.setWrapStyleWord(true);
        proceduresScrollPane = new JScrollPane(txtProcedures);
        proceduresScrollPane.setBounds(300, 265, 310, 100);
        txtProcedures.setEditable(true);


        // Set category
        category = new JLabel("Category:");
        category.setBounds(150, 390, 150, 30);
        category.setFont(new Font("Times New Roman", Font.BOLD, 18));
        category.setForeground(Color.decode("#34261a"));
        

        // Set the input of category
        String[] categories = Category.getAllLabels();
        comboBoxCategory = new JComboBox<>(categories);
        comboBoxCategory.setBounds(300, 390, 150, 30);       
        comboBoxCategory.setBackground(Color.decode("#f2eadc"));
        comboBoxCategory.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        comboBoxCategory.setForeground(Color.BLACK);
        comboBoxCategory.setCursor(new Cursor(Cursor.HAND_CURSOR));

    }

    public void buttons() {
        btnAdd = new JButton("Add");
        btnAdd.setBounds(150, 450, 100, 30);
        btnAdd.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setBackground(Color.decode("#34261a"));
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(270, 450, 100, 30);
        btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setBackground(Color.decode("#34261a"));
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(390, 450, 100, 30);
        btnUpdate.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setBackground(Color.decode("#34261a"));
        btnUpdate.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnClear = new JButton("Clear");
        btnClear.setBounds(510, 450, 100, 30);
        btnClear.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnClear.setForeground(Color.WHITE);
        btnClear.setBackground(Color.decode("#34261a"));
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        home = new ImageIcon("home.png");
        homeButton = new JButton(home);
        homeButton.setBounds(25, 50, 52, 50);
        homeButton.setBorder(BorderFactory.createEmptyBorder());
        homeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        dashBoard = new ImageIcon("collection.png");
        dashButton = new JButton(dashBoard);
        dashButton.setBounds(25, 150, 52, 50);
        dashButton.setBorder(BorderFactory.createEmptyBorder());
        dashButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        
        inbox = new ImageIcon("inbox.png");
        inboxButton = new JButton(inbox);
        inboxButton.setBounds(25, 250, 52, 50);
        inboxButton.setBorder(BorderFactory.createEmptyBorder());
        inboxButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        exit = new ImageIcon("exit.png");
        exitButton = new JButton(exit);
        exitButton.setBounds(25, 450, 52, 50);
        exitButton.setBorder(BorderFactory.createEmptyBorder());
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        
        
        

    }

     public void Table() {
        // Table
        table = new JTable();
        Object[] columns = {"Dish Name", "Ingredients", "Procedures", "Category"};
        model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);
        table.setModel(model);
        table.setBackground(Color.decode("#785a3e"));
        table.setForeground(Color.WHITE);
        table.setSelectionBackground(Color.decode("#34261a"));
        table.setGridColor(Color.BLACK);
        table.setSelectionForeground(Color.WHITE);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setAutoCreateRowSorter(true);
        
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);   
        table.setDefaultRenderer(Object.class, centerRenderer);
         table.setDefaultEditor(Object.class, null);
                 
        pane = new JScrollPane(table);
        pane.getViewport().setBackground(Color.decode("#f2eadc"));
        pane.setBounds(650, 90, 300, 330);
      
        table.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e) {
                try {
                    int i = table.getSelectedRow();
                    txtDishName.setText(model.getValueAt(i, 0).toString());
                    txtIngredients.setText(model.getValueAt(i, 1).toString());
                    txtProcedures.setText(model.getValueAt(i, 2).toString());
                    comboBoxCategory.setSelectedItem(model.getValueAt(i, 3).toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error Occurred.");
                }
            }
        });
    }
       public DefaultTableModel getModel() {
       return model;
   }
    public void saveDataToFile() {    	
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(RECIPES))) {          	
            for (int i = 0; i < model.getRowCount(); i++) {
                String dishName = model.getValueAt(i, 0).toString();
                String ingredients = model.getValueAt(i, 1).toString();
                String procedure = model.getValueAt(i, 2).toString();
                String category = model.getValueAt(i, 3).toString();
                writer.write(dishName + ";" + ingredients + ";" + procedure + ";" + category);
                writer.newLine();
                collectionPanel.saveDishButtonsToFile("dishButtons.ser", model);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void loadDataFromFile() {
        try(BufferedReader reader = new BufferedReader(new FileReader(RECIPES));){
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    String dishName = parts[0];
                    String ingredients = parts[1];
                    String procedure = parts[2];
                    String category = parts[3];
                    Object[] row = {dishName, ingredients, procedure, category};
                    model.addRow(row);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
     public void add() {
        add(homeButton);
        add(dashButton);
        add(inboxButton);
        add(exitButton);
        add(title);
        add(dishName);
        add(txtDishName);
        add(ingredients);
        add(ingredientsScrollPane);
        add(procedure);
        add(proceduresScrollPane);
        add(comboBoxCategory);
        add(category);
        add(btnAdd);
        add(btnDelete);
        add(btnUpdate);
        add(btnClear);
        add(pane); 

    }
    
    public void addActionEvent() {
        btnAdd.addActionListener(this);
        btnDelete.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnClear.addActionListener(this);
        dashButton.addActionListener(this);
        homeButton.addActionListener(this);
        inboxButton.addActionListener(this);
        exitButton.addActionListener(this);
    }
    
      private boolean isDishNameExists(String dishName) {
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(dishName)) {
                return true; // Dish name exists
            }
        }
        return false; // Dish name doesn't exist
    }


    @Override
    public void actionPerformed(ActionEvent e) 
    {
  
       if (e.getSource() == btnAdd) {
            String dishName = txtDishName.getText();
            String ingredients = txtIngredients.getText();
            String procedure = txtProcedures.getText();
            String category = comboBoxCategory.getSelectedItem().toString();

            if (!dishName.isEmpty() && !ingredients.isEmpty() && !procedure.isEmpty()) {
                if (isDishNameExists(dishName)) {
                  
                  
                    // Dish name already exists, prompt the user
                    int choice = JOptionPane.showOptionDialog(
                            this,
                            "The dish name is already there. Do you still want to continue?",
                            "Dish Name Exists",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            new Object[]{"Continue", "Go back"},
                            "Continue"
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        // Continue, add the dish
                        Object[] row = {dishName, ingredients, procedure, category};
                        model.addRow(row);

                        ImageIcon icon = new ImageIcon("dishicon.png");
                        DishData newDishData = new DishData(dishName, ingredients, procedure, category, "dishicon.png");
                        collectionPanel.addDishButton(newDishData);
                        saveDataToFile();
                    }
                    // If choice is NO_OPTION, do nothing (go back)
                } 
                else {
                    // Dish name doesn't exist, proceed to add the dish
                    Object[] row = {dishName, ingredients, procedure, category};
                    model.addRow(row);

                    ImageIcon icon = new ImageIcon("dishicon.png");
                    DishData newDishData = new DishData(dishName, ingredients, procedure, category, "dishicon.png");
                    collectionPanel.addDishButton(newDishData);
                    saveDataToFile();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please fill in Dish Name, Ingredients and Procedures.");
            }
        }
        if (e.getSource() == btnDelete) {
            int i = table.getSelectedRow();
            if (i >= 0) {
                String deletedDishName = model.getValueAt(i, 0).toString();
                model.removeRow(i);
                
                collectionPanel.removeDishButton(deletedDishName);
                saveDataToFile();
            } else { 
                JOptionPane.showMessageDialog(this, "Delete Error.");
            }
        }

        if (e.getSource() == btnUpdate) {
          int i = table.getSelectedRow();
          if (i >= 0) {
              String oldDishName = model.getValueAt(i, 0).toString(); 
              String newDishName = txtDishName.getText();
              model.setValueAt(newDishName, i, 0);
              model.setValueAt(txtIngredients.getText(), i, 1);
              model.setValueAt(txtProcedures.getText(), i,2);
              model.setValueAt(comboBoxCategory.getSelectedItem(), i, 3);
              saveDataToFile();
              
              collectionPanel.updateDishButton(oldDishName, newDishName, txtIngredients.getText(), txtProcedures.getText(), comboBoxCategory.getSelectedItem().toString());
      
              JOptionPane.showMessageDialog(this, "Recipe updated successfully.");
          } else {
              JOptionPane.showMessageDialog(this, "Update Error");
          }            
      }

        if (e.getSource() == btnClear) {
            txtDishName.setText("");
            txtIngredients.setText("");
            txtProcedures.setText("");
            comboBoxCategory.setSelectedIndex(0);
            saveDataToFile();
        }
        
        if (e.getSource() == exitButton) {
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Do you want to log out or exit the program?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[]{"Log Out", "Exit"},
                    "Log Out"
            );
            
            if (choice == JOptionPane.YES_OPTION) {
                
                RecipeLogin login = new RecipeLogin();
                login.setSize(1000, 600);
                login.setLocationRelativeTo(null);
                login.setVisible(true);
                dispose();

                
            } else if (choice == JOptionPane.NO_OPTION) {
                // Exit
                System.exit(0);
            }
        }

        
        if (e.getSource() == homeButton) 
        {
        	mainPanel.setVisible(true);
            title.setVisible(true);
            dishName.setVisible(true);
            txtDishName.setVisible(true);
            ingredients.setVisible(true);
            ingredientsScrollPane.setVisible(true);
            procedure.setVisible(true);
            proceduresScrollPane.setVisible(true);
            comboBoxCategory.setVisible(true);
            category.setVisible(true);
            btnAdd.setVisible(true);
            btnDelete.setVisible(true);
            btnUpdate.setVisible(true);
            btnClear.setVisible(true);
            pane.setVisible(true);
            collectionPanel.setVisible(false);
            inboxPanel.setVisible(false);
        }

        if (e.getSource() == dashButton)
        {
        	mainPanel.setVisible(false);
            title.setVisible(false);
            dishName.setVisible(false);
            txtDishName.setVisible(false);
            ingredients.setVisible(false);
            ingredientsScrollPane.setVisible(false);
            procedure.setVisible(false);
            proceduresScrollPane.setVisible(false);
            comboBoxCategory.setVisible(false);
            category.setVisible(false);
            btnAdd.setVisible(false);
            btnDelete.setVisible(false);
            btnUpdate.setVisible(false);
            btnClear.setVisible(false);
            pane.setVisible(false);
            collectionPanel.setVisible(true);
            inboxPanel.setVisible(false);
            
        }
        
        if (e.getSource() == inboxButton) 
        {
        	   mainPanel.setVisible(false);
            title.setVisible(false);
            dishName.setVisible(false);
            txtDishName.setVisible(false);
            ingredients.setVisible(false);
            ingredientsScrollPane.setVisible(false);
            procedure.setVisible(false);
            proceduresScrollPane.setVisible(false);
            comboBoxCategory.setVisible(false);
            category.setVisible(false);
            btnAdd.setVisible(false);
            btnDelete.setVisible(false);
            btnUpdate.setVisible(false);
            btnClear.setVisible(false);
            pane.setVisible(false);
            collectionPanel.setVisible(false);
            inboxPanel.setVisible(true);
            
        }
        
       }
}
