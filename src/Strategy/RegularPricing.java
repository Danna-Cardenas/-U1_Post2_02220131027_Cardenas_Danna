/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DANNA
 */
public class RegularPricing implements PricingStrategy{
    
    public double calculateFinalPrice(double price) {
        return price; 
 }
    public String getDescription() { return "Precio regular"; }
}
