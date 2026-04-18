package model;

public class FoodItem extends MenuItem {

    public FoodItem(int itemId, String name, double price, boolean isAvailable) {
        super(itemId, name, price, isAvailable);
    }

    @Override
    public String getCategory() { return "FOOD"; }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Category: FOOD";
    }
}