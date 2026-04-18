package model;

public class OrderItem {
    private int orderItemId;
    private int orderId;
    private MenuItem menuItem;
    private int quantity;
    private double unitPrice;

    public OrderItem(int orderItemId, int orderId, MenuItem menuItem, int quantity, double unitPrice) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getOrderItemId() { return orderItemId; }
    public int getOrderId() { return orderId; }
    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getSubtotal() { return unitPrice * quantity; }

    @Override
    public String toString() {
        return menuItem.getName() + " x" + quantity + " @ Rs." + unitPrice + " = Rs." + getSubtotal();
    }
}