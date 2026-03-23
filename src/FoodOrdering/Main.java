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

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RestaurantFacade restaurant = new RestaurantFacade();

        boolean continueOrdering = true;

        while (continueOrdering) {
            restaurant.showMenu();

            System.out.print("\nEnter customer name: ");
            String name = sc.nextLine();

            System.out.print("Enter item name from menu: ");
            String item = sc.nextLine();

            // Automatically define VIP or discount based on customer name
            boolean isVip = name.equalsIgnoreCase("Alice");      // Example: Alice is VIP
            boolean hasDiscount = name.equalsIgnoreCase("Bob");  // Example: Bob gets discount

            Order order = new Order(name, item, isVip, hasDiscount);
            restaurant.processOrder(order);

            System.out.print("\nDo you want to place another order? (yes/no): ");
            String response = sc.nextLine().trim().toLowerCase();
            if (!response.equals("yes")) {
                continueOrdering = false;
            }
        }

        System.out.println("\nAll orders processed. Thank you!");
        sc.close();
    }
}