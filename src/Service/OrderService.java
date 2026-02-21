/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Factory.ProductFactory;
import Model.Product;
import Observer.OrderObserver;
import Observer.OrderSubject;
import Strategy.PricingStrategy;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author DANNA
 */
public class OrderService implements OrderSubject {

    
    private List<Product> products = new ArrayList<>();
    private List<OrderObserver> observers = new ArrayList<>();

    private String orderId;
    private String status;
    private PricingStrategy pricingStrategy;

    
    public OrderService(String orderId, PricingStrategy pricingStrategy) {
        this.orderId = orderId;
        this.status = "CREATED";
        this.pricingStrategy = pricingStrategy;
    }

    // Crea producto usando Factory
    public void addProduct(String type, String name, double price) {
        Product product = ProductFactory.createProduct(type, name, price);
        products.add(product);
    }

    // Calcular total usando Strategy
    public double calculateTotal(PricingStrategy strategy) {

        double total = 0;

        for (Product product : products) {
            total += product.getBasePrice();
        }

        return strategy.calculateFinalPrice(total);
    }

    // Cambiar estado del pedido
    public void changeOrderStatus(String newStatus) {
        String oldStatus = this.status;
        this.status = newStatus;
        notifyObservers(orderId, oldStatus, newStatus);
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String orderId, String oldStatus, String newStatus) {
        for (OrderObserver observer : observers) {
            observer.update(orderId, oldStatus, newStatus);
        }
    }
    public void printOrderSummary(double totalFinal) {

    System.out.println("\n===== RESUMEN DEL PEDIDO =====");
    System.out.println("ID: " + orderId);
    System.out.println("Estado: " + status);

    for (Product product : products) {
        System.out.println("- " + product.getDescription());
    }

    System.out.println("Total con descuento: $" + totalFinal);
}
}
