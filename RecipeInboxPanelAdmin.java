import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;
public class RecipeInboxPanelAdmin extends JPanel {

    private ImageIcon bg, submitIcon;
    private JTextArea txtIngredients;
    private JTextField txtDishName;
    private JScrollPane ingredientsScrollPane;
    private JComboBox<String> comboBoxCategory;
    private JButton btnClear, btnSubmit, btnContinue;
    private RecipeSubmission adminSubmission;
    private RecipeSubmission userSubmission;
    private RecipeOrganizer organizer;
 

    public RecipeInboxPanelAdmin(RecipeOrganizer organizer) {
        this.organizer = organizer;     
        bg = new ImageIcon("inboxAdmin.png");
        setLayout(null);

        submitIcon = new ImageIcon("clicktoviewsubmissions.png");
        btnSubmit = new JButton(submitIcon);
        btnSubmit.setBounds(50, 108, 547, 282);
        btnSubmit.setBorder(BorderFactory.createEmptyBorder());
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));

         
        userSubmission = new RecipeSubmission();
        adminSubmission = new RecipeSubmission();

        btnSubmit.addActionListener(new SubmitButtonActionListener());
        add(btnSubmit);
    }
    

    public RecipeInboxPanelAdmin(RecipeSubmission userSubmission) {
        adminSubmission = new RecipeSubmission();
        adminSubmission.setDishName(userSubmission.getDishName());
        adminSubmission.setProcedures(userSubmission.getProcedures());
        adminSubmission.setIngredients(userSubmission.getIngredients());
        adminSubmission.setCategory(userSubmission.getCategory());
        
        this.userSubmission = userSubmission;
        

        btnContinue = new JButton("Continue");
        btnContinue.setBounds(250, 450, 100, 30);
        btnContinue.addActionListener(new ContinueButtonActionListener());
        add(btnContinue);
    }

    private class SubmitButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnSubmit) {
                displaySubmissionInfo();
            }
        }
    }

    private class ContinueButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnContinue) {
                displayContinueOptions();
            }
        }
    }

   private void displaySubmissionInfo() {
       try (BufferedReader reader = new BufferedReader(new FileReader("Submissions.txt"))) {
           StringBuilder submissionInfo = new StringBuilder();
   
           String line;
           boolean isFirstLine = true; 
           int lineCount = 0;
           while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    break; 
                }
                if (lineCount == 0) {
                    submissionInfo.append("Name: ").append(line).append("\n");
                } else if (lineCount == 1) {
                    submissionInfo.append("Ingredients: ").append(line).append("\n");
                } else if (lineCount == 2) {
                    submissionInfo.append("Procedures: ").append(line).append("\n");;
                } else if (lineCount == 3) {
                    submissionInfo.append("Category: ").append(line).append("\n");;
                } else if (lineCount == 4) {
                    submissionInfo.append("\nSubmitted by: ").append(line);

                         
                    }
                
                lineCount++; 
            }
   
           if (submissionInfo.length() == 0) {
               JOptionPane.showMessageDialog(
                       RecipeInboxPanelAdmin.this,
                       "There's no submission available.",
                       "No Submission",
                       JOptionPane.INFORMATION_MESSAGE
               );
           } else {
               Object[] options = {"Continue"};
               int choice = JOptionPane.showOptionDialog(
                       RecipeInboxPanelAdmin.this,
                       submissionInfo.toString(),
                       "Submissions",
                       JOptionPane.DEFAULT_OPTION,
                       JOptionPane.INFORMATION_MESSAGE,
                       null,
                       options,
                       options[0]
               );
   
               if (choice == 0) {
                   displayContinueOptions();
               }
           }
   
       } catch (IOException ex) {
           ex.printStackTrace();
           JOptionPane.showMessageDialog(
                   RecipeInboxPanelAdmin.this,
                   "Failed to read submission info from file.",
                   "Error",
                   JOptionPane.ERROR_MESSAGE
           );
       }
   }



    private void displayContinueOptions() {
        Object[] options = {"Accept", "Decline"};
        int choice = JOptionPane.showOptionDialog(
                RecipeInboxPanelAdmin.this,
                "Do you want to accept or decline the submission?",
                "Continue Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) 
        {
          acceptSubmission();
        } 
        else if (choice == 1) 
        {
         declineSubmission();
        }
    }
private void acceptSubmission() {
    List<String> submissions = new ArrayList<>();
    String currentLine;

    // Read submissions from the file
    try (BufferedReader reader = new BufferedReader(new FileReader("Submissions.txt"))) {
        while ((currentLine = reader.readLine()) != null) {
            submissions.add(currentLine);
        }
    } catch (IOException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error reading submissions.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (!submissions.isEmpty()) {
        final String dishName = submissions.remove(0);
        final String ingredients = submissions.remove(0);
        final String procedures = submissions.remove(0);
        final String category = submissions.remove(0);

        // Remove one more line as you're doing submissions.remove(0) again in the original code
        submissions.remove(0);

        try {
            // Update the table
            final DefaultTableModel model = organizer.getModel();
            SwingUtilities.invokeLater(() -> model.addRow(new Object[]{dishName, ingredients, procedures, category}));

            // Update your internal data structure (organizer) and save to file
            DishData newData = new DishData(dishName, ingredients, procedures, category, "dishicon.png");
            organizer.getCollectionPanel().addDishButton(newData);
            organizer.saveDataToFile();
            JOptionPane.showMessageDialog(this, "Submission Accepted and Added!", "Accepted", JOptionPane.INFORMATION_MESSAGE);

            // Write the updated submissions back to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Submissions.txt"))) {
                for (String line : submissions) {
                    writer.write(line);
                }
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating submissions file.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            // Write a message to adminResponse.txt
            try (BufferedWriter adminResponseWriter = new BufferedWriter(new FileWriter("adminResponse.txt", true))) {
                adminResponseWriter.write("Your submission is accepted.\n");
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error writing to adminResponse.txt.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Submission format error.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(this, "No submissions to accept.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void declineSubmission() {
    try {
        File file = new File("Submissions.txt");
        if (!file.exists()) {
            System.out.println("Submissions file does not exist.");
            return;
        }

        // Read the declined submission
        BufferedReader reader = new BufferedReader(new FileReader(file));
        StringBuilder content = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
        }

        while ((line = reader.readLine()) != null) {
            content.append(line).append(System.lineSeparator());
        }
        reader.close();

        // Clear the submissions file
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        writer.write(content.toString());
        writer.close();

        // Write a message to adminResponse.txt
        try (BufferedWriter adminResponseWriter = new BufferedWriter(new FileWriter("adminResponse.txt", true))) {
            adminResponseWriter.write("Your submission is declined.\n");
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error writing to adminResponse.txt.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        System.out.println("Submission declined.");
    } catch (IOException e) {
        e.printStackTrace();
    }
}

    private void serializeSubmission(String submissionData) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("dishButtons.ser"))) {
            oos.writeObject(submissionData);
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    RecipeInboxPanelAdmin.this,
                    "Failed to serialize submission data.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }    
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
    }
    
}
