/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
class DiscountHandler extends OrderHandler {
    public void handleRequest(Order order) {
        if (order.hasDiscount) {
            System.out.println("DiscountHandler: Applying discount for " + order.customerName);
        } else if (next != null) {
            next.handleRequest(order);
        }
    }
}
