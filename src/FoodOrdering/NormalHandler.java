/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
class NormalHandler extends OrderHandler {
    public void handleRequest(Order order) {
        System.out.println("NormalHandler: Processing normal order for " + order.customerName);
    }
}
