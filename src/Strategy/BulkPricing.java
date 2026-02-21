/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DANNA
 */
public class BulkPricing implements PricingStrategy {
    
    private int quantity;
    public BulkPricing(int quantity) {
        this.quantity = quantity;
    }
    public double calculateFinalPrice(double originalPrice) {

        if (quantity >= 10) {
            return originalPrice * 0.85;
        }
        return originalPrice;
    }
    public String getDescription() {
        return "Descuento por volumen (>=10 unidades)";
    }
    
}
