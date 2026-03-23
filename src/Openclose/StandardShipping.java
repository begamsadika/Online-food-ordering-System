/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Openclose;

/**
 *
 * @author ASUS
 */
// Concrete class 1 - Standard shipping
class StandardShipping extends ShippingCalculator {
    @Override
    public double calculateShipping(double weight) {
        return weight * 5; // $5 per kg
    }
}