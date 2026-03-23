/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Openclose;

/**
 *
 * @author ASUS
 */
// New shipping type - Overnight shipping
class OvernightShipping extends ShippingCalculator {
    @Override
    public double calculateShipping(double weight) {
        return weight * 20; // $20 per kg for overnight
    }
}
