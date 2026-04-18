package dao;

import model.Beverage;
import model.FoodItem;
import model.MenuItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class MenuItemDAO {

    public boolean addMenuItem(MenuItem item) {
        String sql = "INSERT INTO menu_items (name, category, price, is_available) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, item.getName());
            stmt.setString(2, item.getCategory());
            stmt.setDouble(3, item.getPrice());
            stmt.setBoolean(4, item.isAvailable());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding menu item: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<MenuItem> getAllMenuItems() {
        ArrayList<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items";
        try {
            Statement stmt = DBConnection.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String category = rs.getString("category");
                MenuItem item;
                if (category.equals("FOOD")) {
                    item = new FoodItem(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    );
                } else {
                    item = new Beverage(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    );
                }
                items.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching menu items: " + e.getMessage());
        }
        return items;
    }

    public MenuItem getMenuItemById(int id) {
        String sql = "SELECT * FROM menu_items WHERE item_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String category = rs.getString("category");
                if (category.equals("FOOD")) {
                    return new FoodItem(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    );
                } else {
                    return new Beverage(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching menu item: " + e.getMessage());
        }
        return null;
    }

    public boolean updateMenuItem(MenuItem item) {
        String sql = "UPDATE menu_items SET name = ?, price = ?, is_available = ? WHERE item_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, item.getName());
            stmt.setDouble(2, item.getPrice());
            stmt.setBoolean(3, item.isAvailable());
            stmt.setInt(4, item.getItemId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating menu item: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteMenuItem(int id) {
        String sql = "DELETE FROM menu_items WHERE item_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting menu item: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<MenuItem> searchByCategory(String category) {
        ArrayList<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE category = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, category.toUpperCase());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (category.equalsIgnoreCase("FOOD")) {
                    items.add(new FoodItem(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    ));
                } else {
                    items.add(new Beverage(
                            rs.getInt("item_id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getBoolean("is_available")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching menu items: " + e.getMessage());
        }
        return items;
    }
}