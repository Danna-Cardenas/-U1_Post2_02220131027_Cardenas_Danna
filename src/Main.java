
import Observer.EmailNotifier;
import Observer.LogNotifier;
import Observer.SMSNotifier;
import Service.OrderService;
import Strategy.BlackFridayPricing;
import Strategy.PricingStrategy;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DANNA
 */
public class Main {
    
    public static void main(String[]args){
        
        PricingStrategy strategy = new BlackFridayPricing();

        OrderService orderService = new OrderService("ORD-2026-003", strategy);

        orderService.subscribe(new EmailNotifier());
        orderService.subscribe(new SMSNotifier());
        orderService.subscribe(new LogNotifier());

        orderService.addProduct("electronics", "Laptop Gamer", 3500000);
        orderService.addProduct("clothing", "Chaqueta", 180000);
        orderService.addProduct("food", "Cafe espresso", 25000);

        double total = orderService.calculateTotal(strategy);

        orderService.changeOrderStatus("PROCESSING");
        orderService.changeOrderStatus("SHIPPED");
        orderService.changeOrderStatus("DELIVERED");

        orderService.printOrderSummary(total);
    }
    
}
