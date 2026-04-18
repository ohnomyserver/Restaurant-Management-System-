package ui;

import dao.MenuItemDAO;
import model.Beverage;
import model.FoodItem;
import model.MenuItem;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuItemUI {
    private MenuItemDAO menuItemDAO = new MenuItemDAO();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== MENU MANAGEMENT =====");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View All Menu Items");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Delete Menu Item");
            System.out.println("5. Search by Category");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addMenuItem(); break;
                case 2: viewAllMenuItems(); break;
                case 3: updateMenuItem(); break;
                case 4: deleteMenuItem(); break;
                case 5: searchByCategory(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private void addMenuItem() {
        System.out.println("\n-- Add Menu Item --");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Category (FOOD/BEVERAGE): ");
        String category = scanner.nextLine().trim().toUpperCase();
        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        if (name.isEmpty() || (!category.equals("FOOD") && !category.equals("BEVERAGE"))) {
            System.out.println("Invalid input.");
            return;
        }

        MenuItem item;
        if (category.equals("FOOD")) {
            item = new FoodItem(0, name, price, true);
        } else {
            item = new Beverage(0, name, price, true);
        }

        if (menuItemDAO.addMenuItem(item)) {
            System.out.println("Menu item added successfully!");
        } else {
            System.out.println("Failed to add menu item.");
        }
    }

    private void viewAllMenuItems() {
        ArrayList<MenuItem> items = menuItemDAO.getAllMenuItems();
        if (items.isEmpty()) {
            System.out.println("No menu items found.");
            return;
        }
        System.out.println("\n-- All Menu Items --");
        for (MenuItem item : items) {
            System.out.println(item.getDetails());
        }
    }

    private void updateMenuItem() {
        System.out.print("\nEnter Item ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        MenuItem item = menuItemDAO.getMenuItemById(id);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }
        System.out.println("Current details: " + item.getDetails());
        System.out.print("New Name (" + item.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New Price (" + item.getPrice() + "): ");
        String priceStr = scanner.nextLine().trim();
        System.out.print("Available? (true/false): ");
        String availStr = scanner.nextLine().trim();

        if (!name.isEmpty()) item.setName(name);
        if (!priceStr.isEmpty()) item.setPrice(Double.parseDouble(priceStr));
        if (!availStr.isEmpty()) item.setAvailable(Boolean.parseBoolean(availStr));

        if (menuItemDAO.updateMenuItem(item)) {
            System.out.println("Menu item updated successfully!");
        } else {
            System.out.println("Failed to update menu item.");
        }
    }

    private void deleteMenuItem() {
        System.out.print("\nEnter Item ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        if (menuItemDAO.deleteMenuItem(id)) {
            System.out.println("Menu item deleted successfully!");
        } else {
            System.out.println("Failed to delete menu item.");
        }
    }

    private void searchByCategory() {
        System.out.print("\nEnter category (FOOD/BEVERAGE): ");
        String category = scanner.nextLine().trim();
        ArrayList<MenuItem> items = menuItemDAO.searchByCategory(category);
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }
        for (MenuItem item : items) {
            System.out.println(item.getDetails());
        }
    }
}