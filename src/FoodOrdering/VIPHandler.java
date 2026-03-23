/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
// Concrete Handlers
class VIPHandler extends OrderHandler {
    public void handleRequest(Order order) {
        if (order.isVip) {
            System.out.println("VIPHandler: Processing VIP order for " + order.customerName);
        } else if (next != null) {
            next.handleRequest(order);
        }
    }
}
