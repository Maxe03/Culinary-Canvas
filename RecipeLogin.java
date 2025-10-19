import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class RecipeLogin extends JFrame implements ActionListener
{
    // Declaration

    private JTextField txtusername;
    private JPasswordField txtpassword;
    private JButton btnLogin, btnSignup;
    private ImageIcon icon,icon2;
    private JCheckBox showPassword;
    private static String loggedInUser;
 

    public RecipeLogin()
    {
        title();
        inputs();
        buttons();
        checkbox();
        add();
        addActionEvent();
    }

    public void title()
    {
        setTitle("Culinary Canvas Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setIconImage(Toolkit.getDefaultToolkit().getImage("Logo.png"));
        setContentPane(new JLabel(new ImageIcon("login1.png")));
        setResizable(false);

   
    }

    public void inputs()
    {
       

        // Set the input of username
        txtusername = new JTextField(60);
        txtusername.setBounds(547, 219, 273, 32);
        txtusername.setFont(new Font("Century Gothic", Font.BOLD, 18));
        txtusername.setBackground(Color.decode("#34261a"));
        txtusername.setForeground(Color.WHITE);

     
        
        // Set the input of password
        txtpassword = new JPasswordField(60);
        txtpassword.setBounds(547, 297, 273, 32);
        txtpassword.setFont(new Font("Century Gothic", Font.BOLD, 18));
        txtpassword.setBackground(Color.decode("#34261a"));
        txtpassword.setForeground(Color.WHITE);
        txtpassword.setEchoChar('*');
    }

    public void buttons()
    {
        icon = new ImageIcon("loginicon.png");
        btnLogin = new JButton(icon);
        btnLogin.setBounds(547, 372, 271, 31);
        btnLogin.setBorder(BorderFactory.createEmptyBorder());
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        icon2 = new ImageIcon("signup.png");
        btnSignup = new JButton(icon2);
        btnSignup.setBounds(780, 440, 35, 11);
        btnSignup.setBorder(BorderFactory.createEmptyBorder());
        btnSignup.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void checkbox()
    {
        showPassword = new JCheckBox();  
        showPassword.setBounds(553, 337, 18, 15);
        showPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        showPassword.setBackground(Color.decode("#ede2ce"));
        showPassword.setForeground(Color.decode("#ede2ce"));
        
    }

    public void add()
    {
        JLabel background = new JLabel(new ImageIcon("login1.png"));
        background.setLayout(null);  // Set layout manager to null for manual positioning
        background.add(txtusername);
        background.add(txtpassword);
        background.add(btnLogin);
        background.add(btnSignup);
        background.add(showPassword);
        setContentPane(background);
  
    }

    public void addActionEvent()
    {
        btnLogin.addActionListener(this);
        showPassword.addActionListener(this);
        btnSignup.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            String line;
            String user = txtusername.getText();
            String pass = new String(txtpassword.getPassword());

            if (user.equalsIgnoreCase("admin") && pass.equals("admin")) {
                loggedInUser = "admin";
                dispose();
                JOptionPane.showMessageDialog(this, "Login Successful");

                LoadingScreen loadingScreen = new LoadingScreen();
                loadingScreen.setLoadingText("Loading Recipe Organizer...");
                loadingScreen.setVisible(true);

                SwingUtilities.invokeLater(() -> {
                    loadingScreen.dispose();
                    RecipeOrganizer recipeOrganizerMain = new RecipeOrganizer();
                    recipeOrganizerMain.setSize(1000, 600);
                    recipeOrganizerMain.setLocationRelativeTo(null);
                    recipeOrganizerMain.setVisible(true);
                });
            } else if (!user.equalsIgnoreCase("admin") && !pass.equals("admin") && !user.equalsIgnoreCase("") && !pass.equals("")) {
                boolean error = true;
                try (RandomAccessFile file = new RandomAccessFile("Account.txt", "rw")) {
                    while ((line = file.readLine()) != null) {
                        String[] arr = line.split(",");
                        if (user.equalsIgnoreCase(arr[0]) && pass.equalsIgnoreCase(arr[1])) {
                            loggedInUser = user;
                            error = false;

                            dispose();
                            JOptionPane.showMessageDialog(this, "Login Successful");

                            LoadingScreen loadingScreen = new LoadingScreen();
                            loadingScreen.setLoadingText("Loading Recipe Organizer...");
                            loadingScreen.setVisible(true);

                            SwingUtilities.invokeLater(() -> {
                                loadingScreen.dispose();

                                UserGUI ugui = new UserGUI();
                                ugui.setSize(1000, 600);
                                ugui.setLocationRelativeTo(null);
                                ugui.setVisible(true);
                            });
                        }
                    }
                } catch (IOException ep) {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password");
                }
                if (error) {
                    JOptionPane.showMessageDialog(this, "No Account Found, Sign up Now");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Log-in Details");
            }
        }          
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                txtpassword.setEchoChar((char) 0);
            } else {
                txtpassword.setEchoChar('*');
            }
        }
         if (e.getSource() == btnSignup) {
              dispose();
              LoadingScreen loadingScreen = new LoadingScreen();
              loadingScreen.setLoadingText("Loading Recipe Sign-up...");
              loadingScreen.setVisible(true);
         
              SwingUtilities.invokeLater(() -> {
              loadingScreen.dispose();
              RecipeSignUp sign = new RecipeSignUp();
              sign.setSize(1000, 600);
              sign.setLocationRelativeTo(null);
              sign.setVisible(true);
              });

        }
    }
    
    public static String getLoggedInUser() {
        return loggedInUser;
    }

    
}
