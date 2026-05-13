package model;

public class Menu {
    private int menuId;
    private String mealDate;
    private String mealType;
    private String items;

    public Menu(int menuId, String mealDate, String mealType, String items) {
        this.menuId = menuId;
        this.mealDate = mealDate;
        this.mealType = mealType;
        this.items = items;
    }

    public int getMenuId() {
        return menuId;
    }

    public String getMealDate() {
        return mealDate;
    }

    public String getMealType() {
        return mealType;
    }

    public String getItems() {
        return items;
    }
}