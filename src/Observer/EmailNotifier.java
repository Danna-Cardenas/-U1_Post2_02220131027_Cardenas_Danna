/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author DANNA
 */
public class EmailNotifier implements OrderObserver {
    
    @Override
    public void update(String orderId,String oldStatus, String newStatus){
        System.out.print("Email pedido " + orderId + ": Estado anterior: " + oldStatus + "Nuevo estado" + newStatus);
    }   
    
}
