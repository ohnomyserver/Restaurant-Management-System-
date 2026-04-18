package model;

public abstract class MenuItem {
    private int itemId;
    private String name;
    private double price;
    private boolean isAvailable;

    public MenuItem(int itemId, String name, double price, boolean isAvailable) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public abstract String getCategory();

    public String getDetails() {
        return "ID: " + itemId + " | Name: " + name + " | Price: Rs." + price + " | Available: " + isAvailable;
    }
}