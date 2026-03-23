/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Openclose;

/**
 *
 * @author ASUS
 */
// Main class to run the program
public class Main {
    public static void main(String[] args) {
        CheckoutService service = new CheckoutService();
        double packageWeight = 3.5; // in kg

        ShippingCalculator standard = new StandardShipping();
        ShippingCalculator express = new ExpressShipping();
        ShippingCalculator overnight = new OvernightShipping();

        System.out.println("Standard Shipping:");
        service.shipOrder(standard, packageWeight);

        System.out.println("Express Shipping:");
        service.shipOrder(express, packageWeight);

        System.out.println("Overnight Shipping:");
        service.shipOrder(overnight, packageWeight);
    }
}
