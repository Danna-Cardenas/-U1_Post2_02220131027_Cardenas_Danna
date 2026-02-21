/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DANNA
 */
public class MemberPricing implements PricingStrategy {
    
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice * 0.90; 
 }
    public String getDescription() { return "Descuento miembro(10%)"; }
    
}
