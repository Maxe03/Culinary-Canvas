import javax.swing.*;
import javax.swing.ImageIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
   
   public class testRecipeOrganizer 
   {
       public static void main(String[] args) 
       {
       
           SwingUtilities.invokeLater(() -> {
               LoadingScreen loadingScreen = new LoadingScreen();
               loadingScreen.setVisible(true);
   
               Timer timer = new Timer(2000, new ActionListener() {
                   @Override
                   public void actionPerformed(ActionEvent e) {
                       loadingScreen.dispose();  // Close loading screen
                       showRecipeLogin();
                   }
               });
               timer.setRepeats(false);  // Only execute ActionListener once
               timer.start();
           });
       
   }
   
       private static void showRecipeLogin() 
       {
           SwingUtilities.invokeLater(() -> 
           {
               RecipeLogin recipeLogin = new RecipeLogin();
               recipeLogin.setSize(1000, 600);
               recipeLogin.setLocationRelativeTo(null);
               recipeLogin.setVisible(true);
               
           });
       }
   }
   