/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodOrdering;

/**
 *
 * @author ASUS
 */
// Order class
class Order {
    String customerName;
    String item;
    boolean isVip;
    boolean hasDiscount;

    public Order(String customerName, String item, boolean isVip, boolean hasDiscount) {
        this.customerName = customerName;
        this.item = item;
        this.isVip = isVip;
        this.hasDiscount = hasDiscount;
    }
}
