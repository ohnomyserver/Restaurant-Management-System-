package model;

import java.util.ArrayList;

public class Order {
    private int orderId;
    private int customerId;
    private int tableNumber;
    private String status;
    private String createdAt;
    private ArrayList<OrderItem> orderItems;

    public Order(int orderId, int customerId, int tableNumber, String status, String createdAt) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.tableNumber = tableNumber;
        this.status = status;
        this.createdAt = createdAt;
        this.orderItems = new ArrayList<>();
    }

    // Overloaded method - addItem with default quantity 1
    public void addItem(OrderItem item) {
        orderItems.add(item);
    }

    // Overloaded method - addItem with specific quantity
    public void addItem(OrderItem item, int quantity) {
        item.setQuantity(quantity);
        orderItems.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : orderItems) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public int getTableNumber() { return tableNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCreatedAt() { return createdAt; }
    public ArrayList<OrderItem> getOrderItems() { return orderItems; }

    @Override
    public String toString() {
        return "Order ID: " + orderId + " | Customer ID: " + customerId +
                " | Table: " + tableNumber + " | Status: " + status + " | Date: " + createdAt;
    }
}