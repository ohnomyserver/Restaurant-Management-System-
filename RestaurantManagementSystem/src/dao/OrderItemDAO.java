package dao;

import model.OrderItem;
import model.MenuItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class OrderItemDAO {

    public boolean addOrderItem(int orderId, MenuItem menuItem, int quantity) {
        String sql = "INSERT INTO order_items (order_id, item_id, quantity, unit_price) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, orderId);
            stmt.setInt(2, menuItem.getItemId());
            stmt.setInt(3, quantity);
            stmt.setDouble(4, menuItem.getPrice());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding order item: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<OrderItem> getItemsByOrderId(int orderId) {
        ArrayList<OrderItem> items = new ArrayList<>();
        String sql = "SELECT oi.*, mi.name, mi.category, mi.is_available " +
                "FROM order_items oi JOIN menu_items mi ON oi.item_id = mi.item_id " +
                "WHERE oi.order_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, orderId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                MenuItem menuItem;
                if (rs.getString("category").equals("FOOD")) {
                    menuItem = new model.FoodItem(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("unit_price"),
                            rs.getBoolean("is_available")
                    );
                } else {
                    menuItem = new model.Beverage(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("unit_price"),
                            rs.getBoolean("is_available")
                    );
                }
                items.add(new OrderItem(
                        rs.getInt("order_item_id"),
                        rs.getInt("order_id"),
                        menuItem,
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching order items: " + e.getMessage());
        }
        return items;
    }
}