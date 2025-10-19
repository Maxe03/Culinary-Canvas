import java.io.Serializable;

public class DishData implements Serializable 
{
    private String dishName;
    private String ingredients;
    private String procedure;
    private String category;
    private String iconPath = "dishicon.png";

    public DishData(String dishName, String ingredients, String procedure, String category, String iconPath) 
    {
        this.dishName = dishName;
        this.ingredients = ingredients;
        this.procedure = procedure;
        this.category = category;
        this.iconPath = iconPath;
    }

    // Getters
    public String getName() 
    { 
      return dishName; 
    }
    
    public String getIngredients() 
    { 
      return ingredients; 
    }
    
    public String getProcedures() 
    { 
      return procedure; 
    }
   
    public String getCategory() 
    { 
      return category; 
    }
    
    public String getIconPath() 
    { 
    
    return iconPath; 
    
    }
  
}
