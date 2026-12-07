package FoodDeliveryApp;

public class CartItem {
    private String itemID;
    private String name;
    private String description;
    private double unitPrice;
    private Menu menu;
    private int servingSize;
    private ItemStatus status;
    private FoodType foodType;

    public CartItem(String itemID, String name, String description, double unitPrice, int servingSize, ItemStatus status, FoodType foodType, Menu menu) {
        this.itemID = itemID;
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;
        this.servingSize = servingSize;
        this.status = status;
        this.foodType = foodType;
        this.menu = menu;
    }

    public String getItemID() {
        return itemID;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public Menu getMenu() {
        return menu;
    }
}
