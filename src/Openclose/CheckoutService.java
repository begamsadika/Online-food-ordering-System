/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Openclose;

/**
 *
 * @author ASUS
 */
// Service class that uses ShippingCalculator
class CheckoutService {
    public void shipOrder(ShippingCalculator calculator, double weight) {
        double cost = calculator.calculateShipping(weight);
        System.out.println("Shipping cost: $" + cost);
    }
}
