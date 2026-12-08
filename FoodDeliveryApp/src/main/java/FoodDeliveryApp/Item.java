package FoodDeliveryApp;

public class Item {
    private String itemID;
    private String name;
    private String description;
    private double unitPrice;
    private Menu menu;
    private int servingSize;
    private ItemStatus status;
    private FoodType foodType;

    public Item(String itemID, String name, String description, double unitPrice, Menu menu, int servingSize, ItemStatus status, FoodType foodType) {
        this.itemID = itemID;
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;
        this.menu = menu;
        this.servingSize = servingSize;
        this.status = status;
        this.foodType = foodType;
    }
}
