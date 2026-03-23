/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
import java.util.ArrayList;

public class MenuManager {
    private static MenuManager instance;
    private ArrayList<String> menuItems;

    private MenuManager() {
        menuItems = new ArrayList<>();
        menuItems.add("Burger");
        menuItems.add("Pizza");
        menuItems.add("Pasta");
        menuItems.add("Sushi");
        menuItems.add("Fries");
    }

    public static MenuManager getInstance() {
        if (instance == null) {
            instance = new MenuManager();
        }
        return instance;
    }

    public ArrayList<String> getMenuItems() {
        return menuItems;
    }
}