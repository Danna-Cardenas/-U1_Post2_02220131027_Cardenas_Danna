/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DANNA
 */
public class Food extends Product{
    
    private int expirationDay;
    
    public Food(String name, double basePrice, int expirationDay){
        super(name, basePrice, "Food");
        this.expirationDay = expirationDay;
    }
    public double calculateShipping(){return basePrice * 0.05;}
    
    @Override 
    public String getDescription(){
        return name + "[Comida] - expira en: " + expirationDay + "dias";  
    }
}
