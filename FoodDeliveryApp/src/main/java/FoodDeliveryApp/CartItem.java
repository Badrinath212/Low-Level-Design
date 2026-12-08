package FoodDeliveryApp;

import java.util.Objects;

public class CartItem {
    private final String itemID;
    private final String name;
    private final String description;
    private final double unitPrice;
    private final Menu menu;
    private final int servingSize;
    private final ItemStatus status;
    private final FoodType foodType;

    public CartItem(String itemID, String name, String description, double unitPrice, int servingSize, ItemStatus status, FoodType foodType, Menu menu) {
        this.itemID = Objects.requireNonNull(itemID, "Item ID cannot be null");
        this.name = Objects.requireNonNull(name, "Item name cannot be null");
        this.description = description;
        if (!Double.isFinite(unitPrice) || unitPrice < 0) {
            throw new IllegalArgumentException("Unit price must be a finite, non-negative value.");
        }
        if (servingSize <= 0) {
            throw new IllegalArgumentException("Serving size must be greater than zero.");
        }
        this.unitPrice = unitPrice;
        this.servingSize = servingSize;
        this.status = Objects.requireNonNull(status, "Item status cannot be null");
        this.foodType = Objects.requireNonNull(foodType, "Food type cannot be null");
        this.menu = Objects.requireNonNull(menu, "Menu cannot be null");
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
