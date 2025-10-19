import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class UserGUI extends JFrame implements ActionListener {

    // Declaration
	//FileIO
	private final String RECIPES = "recipe_data.txt";
	// Prompt statements
    private JLabel title;
    private JLabel dishName;
    private JLabel ingredients;
    private JLabel category;

    // Inputs
    private JTextField txtDishName;
    private JTextArea txtIngredients;
    private JComboBox<String> comboBoxCategory;
    private JScrollPane ingredientsScrollPane;
    
    //Menu Panel
    private JPanel mainPanel;
    private RecipeCollectionPanel collectionPanel;
    private RecipeInboxPanel inboxPanel;
    private ImageIcon home, dashBoard, inbox, exit;
    private JButton homeButton, dashButton, inboxButton, exitButton;

    // Table
    private JTable table;
    private DefaultTableModel model;
    private JScrollPane pane;
    
    

    public UserGUI() 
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
        
        mainPanel = new ImagePanel("UserHome.png");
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
    
    private void InboxPanel() {
        // Set up the Inbox Panel
        inboxPanel = new RecipeInboxPanel();
        inboxPanel.setBounds(100, 0, 1000, 600);
        inboxPanel.setVisible(false); 

    }
    
    
    

    public void title() {
        // Set title
        title = new JLabel("RECIPE ORGANIZER");
        title.setFont(new Font("Times New Roman", Font.BOLD, 46));
        title.setForeground(Color.decode("#34261a"));
        title.setBounds(300, 35, 600, 60);
    }

    public void inputs() {
        // Set dish name
        dishName = new JLabel("Dish Name:");
        dishName.setBounds(150, 120, 150, 30);
        dishName.setFont(new Font("Times New Roman", Font.BOLD, 18));
        dishName.setForeground(Color.decode("#34261a"));

        // Set the input of dish name
        txtDishName = new JTextField(60);
        txtDishName.setBounds(300, 120, 310, 30);
        txtDishName.setFont(new Font("Times New Roman", Font.BOLD, 18));
        txtDishName.setForeground(Color.BLACK);
        txtDishName.setBackground(Color.decode("#f2eadc"));

        // Set ingredients
        ingredients = new JLabel("Ingredients:");
        ingredients.setBounds(150, 170, 150, 30);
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
        ingredientsScrollPane.setBounds(300, 170, 310, 100);
         
         // Allow the user to place the cursor and type into the JTextArea
        txtIngredients.setEditable(true);


        // Set category
        category = new JLabel("Category:");
        category.setBounds(150, 290, 150, 30);
        category.setFont(new Font("Times New Roman", Font.BOLD, 18));
        category.setForeground(Color.decode("#34261a"));

        // Set the input of category
        String[] categories = Category.getAllLabels();
        comboBoxCategory = new JComboBox<>(categories);
        comboBoxCategory.setBounds(300, 290, 150, 30);       
        comboBoxCategory.setBackground(Color.decode("#f2eadc"));
        comboBoxCategory.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        comboBoxCategory.setForeground(Color.BLACK);

    }

    public void buttons() {
                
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
        Object[] columns = {"Dish Name", "Ingredients", "Category"};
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
        
        pane = new JScrollPane(table);
        pane.getViewport().setBackground(Color.decode("#f2eadc"));
        pane.setBounds(650, 120, 300, 330);
      

        // Get selected row data from table to textfields
        table.addMouseListener(new MouseAdapter() 
        {
            public void mouseClicked(MouseEvent e) {
                try {
                    int i = table.getSelectedRow();
                    txtDishName.setText(model.getValueAt(i, 0).toString());
                    txtIngredients.setText(model.getValueAt(i, 1).toString());
                    comboBoxCategory.setSelectedItem(model.getValueAt(i, 2).toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error Occurred.");
                }
            }
        });
    }
       public DefaultTableModel getModel() {
       return model;
   }

    private void saveDataToFile() {    	
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(RECIPES))) {          	
            for (int i = 0; i < model.getRowCount(); i++) {
                String dishName = model.getValueAt(i, 0).toString();
                String ingredients = model.getValueAt(i, 1).toString();
                String category = model.getValueAt(i, 2).toString();
                writer.write(dishName + ";" + ingredients + ";" + category);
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
                if (parts.length == 3) {
                    String dishName = parts[0];
                    String ingredients = parts[1];
                    String category = parts[2];
                    Object[] row = {dishName, ingredients, category};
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
        //add(title);
        //add(dishName);
        //add(txtDishName);
        //add(ingredients);
        //add(ingredientsScrollPane);
        //add(comboBoxCategory);
        //add(category);
        //add(pane); 

    }
    
    public void addActionEvent() {
        dashButton.addActionListener(this);
        homeButton.addActionListener(this);
        inboxButton.addActionListener(this);
        exitButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {
          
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
            title.setVisible(false);
            dishName.setVisible(false);
            txtDishName.setVisible(false);
            ingredients.setVisible(false);
            ingredientsScrollPane.setVisible(false);
            comboBoxCategory.setVisible(false);
            category.setVisible(false);
            pane.setVisible(false);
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
            comboBoxCategory.setVisible(false);
            category.setVisible(false);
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
            comboBoxCategory.setVisible(false);
            category.setVisible(false);
            pane.setVisible(false);
            collectionPanel.setVisible(false);
            inboxPanel.setVisible(true);
            
        }
        
       }
}
