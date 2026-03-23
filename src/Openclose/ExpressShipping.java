/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Openclose;

/**
 *
 * @author ASUS
 */
// Concrete class 2 - Express shipping
class ExpressShipping extends ShippingCalculator {
    @Override
    public double calculateShipping(double weight) {
        return weight * 10; // $10 per kg for express
    }
}
