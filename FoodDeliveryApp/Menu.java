package FoodDeliveryApp;

import java.util.List;

public class Menu {
    private String menuID;
    private Restaurant restaurant;
    private List<Item> items;

    public String getMenuID() {
        return menuID;
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }
}
