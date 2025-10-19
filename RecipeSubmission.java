import java.awt.*;
import javax.swing.*;
import javax.swing.JScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RecipeSubmission implements RecipeSubmissionInterface{
    private String dishName;
    private String ingredients;
    private String category;
    private String submittedBy;
    private String procedures;
    
    public RecipeSubmission() {}

    public RecipeSubmission(String dishName, String ingredients, String procedures, String category, String submittedBy) 
    {
      this.dishName = dishName;
      this.ingredients = ingredients;
      this.procedures = procedures;
      this.category = category;
      this.submittedBy = submittedBy;
    }
    
     public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }
    
    public String getProcedures() {
        return procedures;
    }

    public void setProcedures(String procedures) {
        this.procedures = procedures;
    }


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setSubmittedBy(String submittedBy) {
        this.submittedBy = submittedBy;
    }

    public String getSubmittedBy() {
        return submittedBy;
    }


}