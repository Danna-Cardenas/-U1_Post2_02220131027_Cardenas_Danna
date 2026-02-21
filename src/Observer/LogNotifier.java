/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author DANNA
 */
public class LogNotifier implements OrderObserver {
    
    @Override
    public void update(String orderId,String oldStatus, String newStatus){
        System.out.println(
        "Registro pedido " + orderId +
        " cambio de " + oldStatus +
        " a " + newStatus);
    }
    
    
    
}
