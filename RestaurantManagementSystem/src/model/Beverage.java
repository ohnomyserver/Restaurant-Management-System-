package model;

public class Beverage extends MenuItem {

    public Beverage(int itemId, String name, double price, boolean isAvailable) {
        super(itemId, name, price, isAvailable);
    }

    @Override
    public String getCategory() { return "BEVERAGE"; }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Category: BEVERAGE";
    }
}