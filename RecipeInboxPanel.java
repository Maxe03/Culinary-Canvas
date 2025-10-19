import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class RecipeInboxPanel extends JPanel {

    private ImageIcon bg, clearIcon, submitIcon, notificationIcon, notificationIconRed;;
    private JTextArea txtIngredients, txtProcedures;
    private JTextField txtDishName;
    private JScrollPane ingredientsScrollPane, proceduresScrollPane;
    private JComboBox<String> comboBoxCategory;
    private JButton btnClear, btnSubmit, btnNotification;
    private RecipeSubmission userSubmission;

    public RecipeInboxPanel() {
        bg = new ImageIcon("inboxpanel.png");
        
        
        setLayout(null);
        userSubmission = new RecipeSubmission();

        txtDishName = new JTextField(60);
        txtDishName.setBounds(235, 114, 310, 30);
        txtDishName.setFont(new Font("Times New Roman", Font.BOLD, 18));
        txtDishName.setForeground(Color.WHITE);
        txtDishName.setBackground(Color.decode("#34261a"));

        txtIngredients = new JTextArea();
        txtIngredients.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtIngredients.setForeground(Color.WHITE);
        txtIngredients.setBackground(Color.decode("#34261a"));
        txtIngredients.setLineWrap(true);
        txtIngredients.setWrapStyleWord(true);
        txtIngredients.setEditable(true);
        ingredientsScrollPane = new JScrollPane(txtIngredients);
        ingredientsScrollPane.setBounds(235, 165, 310, 100);
        
        txtProcedures = new JTextArea();
        txtProcedures.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        txtProcedures.setForeground(Color.WHITE);
        txtProcedures.setBackground(Color.decode("#34261a"));
        txtProcedures.setLineWrap(true);
        txtProcedures.setWrapStyleWord(true);
        txtProcedures.setEditable(true);
        proceduresScrollPane = new JScrollPane(txtProcedures);
        proceduresScrollPane.setBounds(235, 282, 310, 100);

        String[] categories = Category.getAllLabels();
        comboBoxCategory = new JComboBox<>(categories);
        comboBoxCategory.setBounds(235, 400, 150, 30);
        comboBoxCategory.setBackground(Color.WHITE);
        comboBoxCategory.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        comboBoxCategory.setForeground(Color.BLACK);

        clearIcon = new ImageIcon("clear.png");
        btnClear = new JButton(clearIcon);
        btnClear.setBounds(430, 400, 115, 27);
        btnClear.setBorder(BorderFactory.createEmptyBorder());
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnClear.addActionListener(new ClearButtonActionListener());

        submitIcon = new ImageIcon("submit.png");
        btnSubmit = new JButton(submitIcon);
        btnSubmit.setBounds(235, 454, 310, 30);
        btnSubmit.setBorder(BorderFactory.createEmptyBorder());
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        
        notificationIcon = new ImageIcon("notificationIcon.png");
        notificationIconRed = new ImageIcon("notificationIconRed.png");

        btnNotification = new JButton(notificationIcon);
        btnNotification.setBounds(530, 40, 49, 48);
        btnNotification.setBorder(BorderFactory.createEmptyBorder());
        btnNotification.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnNotification.addActionListener(new NotificationButtonActionListener());


        btnClear.addActionListener(new ClearButtonActionListener());
        btnSubmit.addActionListener(new SubmitButtonActionListener());
        btnNotification.addActionListener(new SubmitButtonActionListener());
      
        add(txtDishName);
        add(proceduresScrollPane);
        add(ingredientsScrollPane);
        add(comboBoxCategory);
        add(btnClear);
        add(btnSubmit);
        add(btnNotification);
        
        checkNotificationStatus();

      
    }

  private class SubmitButtonActionListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            // Retrieve the currently logged-in user
            String loggedInUser = RecipeLogin.getLoggedInUser();

            // Check if the user is logged in
            if (loggedInUser == null || loggedInUser.isEmpty()) {
                JOptionPane.showMessageDialog(
                        RecipeInboxPanel.this,
                        "Please log in before submitting a recipe.",
                        "Login Required",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            userSubmission.setDishName(txtDishName.getText().trim());
            userSubmission.setIngredients(txtIngredients.getText().trim());
            userSubmission.setProcedures(txtProcedures.getText().trim());
            userSubmission.setCategory(comboBoxCategory.getSelectedItem().toString());

            // Set the currently logged-in user to the submission
            userSubmission.setSubmittedBy(loggedInUser);

            String dishName = userSubmission.getDishName();
            String ingredients = userSubmission.getIngredients();
            String procedures = userSubmission.getProcedures();
            String category = userSubmission.getCategory();
            String submittedBy = userSubmission.getSubmittedBy();

            if (dishName.isEmpty() || ingredients.isEmpty() || procedures.isEmpty()) {
                JOptionPane.showMessageDialog(
                        RecipeInboxPanel.this,
                        "Dish name, ingredients and procedures cannot be empty.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            } else {
                writeSubmissionToFile(userSubmission);

                String message = "Thank you for sharing your recipe!\n\n"
                                 + "Dish Name: " + dishName + "\n"
                                 + "Ingredients: " + ingredients + "\n"
                                 + "Procedures: " + procedures + "\n"
                                 + "Category: " + category + "\n"
                                 + "Submitted by: " + submittedBy;
                                 
                JOptionPane.showMessageDialog(
                        RecipeInboxPanel.this,
                        message,
                        "Submission Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }

        private void writeSubmissionToFile(RecipeSubmission submission) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Submissions.txt", true))) {
                writer.write(submission.getDishName() + "\n");
                writer.write(submission.getIngredients() + "\n");
                writer.write(submission.getProcedures() + "\n");
                writer.write(submission.getCategory() + "\n");
                writer.write(submission.getSubmittedBy() + "\n");
                writer.newLine();
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        RecipeInboxPanel.this,
                        "Failed to write submission to file.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private class ClearButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnClear) {
                txtDishName.setText("");
                txtIngredients.setText("");
                txtProcedures.setText("");
                comboBoxCategory.setSelectedIndex(-1);
            }
        }
    }
    
    private class NotificationButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Read content from adminResponse.txt
            try (BufferedReader reader = new BufferedReader(new FileReader("adminResponse.txt"))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }

                if (content.length() > 0) {
                    // Display content using JOptionPane
                    JOptionPane.showMessageDialog(
                            RecipeInboxPanel.this,
                            content.toString(),
                            "Admin Response",
                            JOptionPane.INFORMATION_MESSAGE);

                    // Clear content in adminResponse.txt
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter("adminResponse.txt"))) {
                        writer.write("");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(
                                RecipeInboxPanel.this,
                                "Failed to clear adminResponse.txt",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                } else {
                    JOptionPane.showMessageDialog(
                            RecipeInboxPanel.this,
                            "No new notifications.",
                            "Notification",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }

                // Update notification icon based on the content status
                checkNotificationStatus();
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        RecipeInboxPanel.this,
                        "Failed to read adminResponse.txt",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void checkNotificationStatus() {
        // Check if adminResponse.txt has content and update notification icon
        File adminResponseFile = new File("adminResponse.txt");
        if (adminResponseFile.exists() && adminResponseFile.length() > 0) {
            btnNotification.setIcon(notificationIconRed);
        } else {
            btnNotification.setIcon(notificationIcon);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
    }
}
