/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartresturantproject.models;

/**
 *
 * @author Ahmad Monther Issa Shoblaq
 */

// customer order
public class Order {
    
    private int orderId;
    private int tableNumber;
    private String items;
    private double total;
    private String status;
    
    public Order(int orderId, int tableNumber, String items, double total, String status) {
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.items = items;
        this.total = total;
        this.status = status;
    }
    
    public int getOrderId() { 
        return orderId;
    }
    
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    
    public int getTableNumber() { 
        return tableNumber; 
    }
    
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }
    
    public String getItems() { 
        return items;
    }
    
    public void setItems(String items) {
        this.items = items;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getStatus() {
        return status; 
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}