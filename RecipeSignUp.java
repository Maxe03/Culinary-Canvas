import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.nio.file.*;
import java.io.*;

public class RecipeSignUp extends JFrame implements ActionListener
{
    // Declaration
    private JLabel title;
    private JLabel username;
    private JLabel password;
    private JTextField txtusername;
    private JPasswordField txtpassword;
    private JButton btnConfirm;
    private JButton btnCancel;
    private JCheckBox showPassword;
    private ImageIcon icon, icon2;

    public RecipeSignUp()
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
        setTitle("Culinary Canvas Signup");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setIconImage(Toolkit.getDefaultToolkit().getImage("Logo.png"));
        setContentPane(new JLabel(new ImageIcon("signupbg.png")));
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
        icon = new ImageIcon("signup1.png");
        btnConfirm = new JButton(icon);
        btnConfirm.setBounds(547, 372, 271, 31);
        btnConfirm.setBorder(BorderFactory.createEmptyBorder());
        
        icon2 = new ImageIcon("signinbutton.png");
        btnCancel = new JButton(icon2);
        btnCancel.setBounds(783, 440, 35, 11);
        btnCancel.setBorder(BorderFactory.createEmptyBorder());

    }

    public void checkbox()
    {
        showPassword = new JCheckBox();
        showPassword.setBounds(553, 337, 18, 15);   
        showPassword.setBackground(Color.decode("#ede2ce"));
        showPassword.setForeground(Color.decode("#ede2ce"));
    }

    public void add()
    {
        add(txtusername);
        add(txtpassword);
        add(btnConfirm);
        add(btnCancel);
        add(showPassword);
    }

    public void addActionEvent()
    {
        btnCancel.addActionListener(this);
        btnConfirm.addActionListener(this);
        showPassword.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {
        if (e.getSource() == btnConfirm) 
        {
            String line;
            String user = txtusername.getText();
            String pass = new String(txtpassword.getPassword());

            if (user.equalsIgnoreCase("admin") && pass.equals("admin")) {
                dispose();
                JOptionPane.showMessageDialog(this, "Invalid: due to Predetermined Position");

                LoadingScreen loadingScreen = new LoadingScreen();
                loadingScreen.setLoadingText("Loading Recipe Log-in...");
                loadingScreen.setVisible(true);

                SwingUtilities.invokeLater(() -> {
                    loadingScreen.dispose();
                    RecipeLogin logIn = new RecipeLogin();
                    logIn.setSize(1000, 600);
                    logIn.setLocationRelativeTo(null);
                    logIn.setVisible(true);
                });
            }
             else if(!user.equalsIgnoreCase("") && !pass.equals(""))
              { 
                try(RandomAccessFile file = new RandomAccessFile("Account.txt", "rw"))
                 {
                   boolean permission = true;
                   while((line = file.readLine()) != null)
                    {
                      String[] arr = line.split(",");
                      if(user.equalsIgnoreCase(arr[0])&&pass.equalsIgnoreCase(arr[1]))
                       {
                         permission = false;
                         dispose();
                         JOptionPane.showMessageDialog(this, "Invalid: Username and Password is taken");
         
                         LoadingScreen loadingScreen = new LoadingScreen();
                         loadingScreen.setLoadingText("Loading Recipe Log-in...");
                         loadingScreen.setVisible(true);
         
                         SwingUtilities.invokeLater(() -> {
                             loadingScreen.dispose();
                             RecipeLogin logIn = new RecipeLogin();
                             logIn.setSize(1000, 600);
                             logIn.setLocationRelativeTo(null);
                             logIn.setVisible(true);
                         });

                       }
                      
                    }
                    if(permission)
                     {
                         file.seek(file.length());
                         file.writeBytes(user + "," + pass + "\n");
                         dispose();
                         JOptionPane.showMessageDialog(this, "Sign-Up Successful");
         
                         LoadingScreen loadingScreen = new LoadingScreen();
                         loadingScreen.setLoadingText("Loading Recipe Log-in...");
                         loadingScreen.setVisible(true);
         
                         SwingUtilities.invokeLater(() -> {
                             loadingScreen.dispose();
                             RecipeLogin logIn = new RecipeLogin();
                             logIn.setSize(1000, 600);
                             logIn.setLocationRelativeTo(null);
                             logIn.setVisible(true);
                         });

                     }
                 }
                  catch(IOException ep)
                   {
                     JOptionPane.showMessageDialog(this, "Invalid Username or Password");
                   }
              }
              else
               {
                JOptionPane.showMessageDialog(this, "Invalid Sign-up");
               }
            }
          
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                txtpassword.setEchoChar((char) 0);
            } else {
                txtpassword.setEchoChar('*');
            }
        }
        
        if (e.getSource() == btnCancel) {
           dispose();
                JOptionPane.showMessageDialog(this, "Return To Log In");

                LoadingScreen loadingScreen = new LoadingScreen();
                loadingScreen.setLoadingText("Loading Recipe Log-in...");
                loadingScreen.setVisible(true);

                SwingUtilities.invokeLater(() -> {
                    loadingScreen.dispose();
                    RecipeLogin logIn = new RecipeLogin();
                    logIn.setSize(1000, 600);
                    logIn.setLocationRelativeTo(null);
                    logIn.setVisible(true);
                });
        }

        
            /*public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecipeSignUp recipeLogin = new RecipeSignUp();
            recipeLogin.setSize(650, 550);
            recipeLogin.setLocationRelativeTo(null);
            recipeLogin.setVisible(true);
        });
    }*/
 }
}