package FoodDeliveryApp;

import java.util.List;

public class Menu {
    private String menuID;
    private Restaurant restaurant;
    private List<Item> items;

    public Menu(String menuID, Restaurant restaurant, List<Item> items) {
        this.menuID = menuID;
        this.restaurant = restaurant;
        this.items = items;
    }

    public String getMenuID() {
        return menuID;
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}
