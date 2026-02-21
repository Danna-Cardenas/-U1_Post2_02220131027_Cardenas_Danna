/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DANNA
 */
public class Electronics extends Product {
  
    private int warrantyMonths;
    
    public Electronics(String name, double basePrice, int warrantyMonths){
        super(name, basePrice, "Electronics");
        this.warrantyMonths = warrantyMonths;
    }
    
    // Shipping basado en peso/fragilidad
    public double calculateShipping() { return basePrice * 0.05; }
    
    public String getDescription() {
    return name + " [Electronica] - Garantia: " + warrantyMonths + " meses";
 
    
}
}
