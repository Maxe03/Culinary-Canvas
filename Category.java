public enum Category {
    APPETIZER("Appetizer"), MAIN_COURSE("Main Course"), DESSERT("Dessert"), BEVERAGE("Beverage"), SNACK("Snack");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static String[] getAllLabels() {
        Category[] categories = Category.values();
        String[] labels = new String[categories.length];
        for (int i = 0; i < categories.length; i++) {
            labels[i] = categories[i].getLabel();
        }
        return labels;
    }
}
