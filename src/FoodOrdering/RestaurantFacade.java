/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class RestaurantFacade {
    private MenuManager menu = MenuManager.getInstance();

    public void showMenu() {
        System.out.println("\n---- Menu ----");
        int i = 1;
        for (String item : menu.getMenuItems()) {
            System.out.println(i + ". " + item);
            i++;
        }
    }

    public void processOrder(Order order) {
        // Chain of Responsibility
        VIPHandler vip = new VIPHandler();
        DiscountHandler discount = new DiscountHandler();
        NormalHandler normal = new NormalHandler();

        vip.setNext(discount);
        discount.setNext(normal);

        vip.handleRequest(order);

        // Command Pattern
        Command placeOrder = new PlaceOrderCommand(order);
        placeOrder.execute();
    }
}