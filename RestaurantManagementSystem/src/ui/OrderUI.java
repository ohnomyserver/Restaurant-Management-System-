package ui;

import dao.CustomerDAO;
import dao.MenuItemDAO;
import dao.OrderDAO;
import dao.OrderItemDAO;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class OrderUI {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();
    private MenuItemDAO menuItemDAO = new MenuItemDAO();
    private CustomerDAO customerDAO = new CustomerDAO();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. Place New Order");
            System.out.println("2. View All Orders");
            System.out.println("3. View Order Details & Bill");
            System.out.println("4. Update Order Status");
            System.out.println("5. Cancel Order");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: placeOrder(); break;
                case 2: viewAllOrders(); break;
                case 3: viewOrderDetails(); break;
                case 4: updateStatus(); break;
                case 5: cancelOrder(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private void placeOrder() {
        System.out.println("\n-- Place New Order --");
        System.out.print("Enter Customer ID: ");
        int customerId = Integer.parseInt(scanner.nextLine().trim());

        Customer customer = customerDAO.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.print("Enter Table Number: ");
        int tableNumber = Integer.parseInt(scanner.nextLine().trim());

        Order order = new Order(0, customerId, tableNumber, "PENDING", "");
        int orderId = orderDAO.placeOrder(order);

        if (orderId == -1) {
            System.out.println("Failed to place order.");
            return;
        }

        System.out.println("Order created with ID: " + orderId);

        // Show menu and add items
        ArrayList<MenuItem> menuItems = menuItemDAO.getAllMenuItems();
        System.out.println("\n-- Available Menu Items --");
        for (MenuItem item : menuItems) {
            System.out.println(item.getDetails());
        }

        String addMore = "yes";
        while (addMore.equalsIgnoreCase("yes")) {
            System.out.print("\nEnter Item ID to add: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            MenuItem menuItem = menuItemDAO.getMenuItemById(itemId);
            if (menuItem == null) {
                System.out.println("Item not found.");
            } else {
                if (orderItemDAO.addOrderItem(orderId, menuItem, quantity)) {
                    System.out.println(menuItem.getName() + " x" + quantity + " added.");
                }
            }
            System.out.print("Add another item? (yes/no): ");
            addMore = scanner.nextLine().trim();
        }
        System.out.println("Order placed successfully!");
    }

    private void viewAllOrders() {
        ArrayList<Order> orders = orderDAO.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        System.out.println("\n-- All Orders --");
        for (Order o : orders) {
            System.out.println(o);
        }
    }

    private void viewOrderDetails() {
        System.out.print("\nEnter Order ID: ");
        int orderId = Integer.parseInt(scanner.nextLine().trim());
        Order order = orderDAO.getOrderById(orderId);
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

        ArrayList<OrderItem> items = orderItemDAO.getItemsByOrderId(orderId);
        order.getOrderItems().addAll(items);

        System.out.println("\n===== ORDER DETAILS =====");
        System.out.println(order);
        System.out.println("\n-- Items --");
        for (OrderItem item : items) {
            System.out.println(item);
        }
        System.out.println("-------------------------");
        System.out.printf("TOTAL: Rs. %.2f%n", order.calculateTotal());
        System.out.println("=========================");
    }

    private void updateStatus() {
        System.out.print("\nEnter Order ID: ");
        int orderId = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("Select new status:");
        System.out.println("1. PREPARING");
        System.out.println("2. SERVED");
        System.out.println("3. PAID");
        System.out.print("Enter choice: ");
        int choice = Integer.parseInt(scanner.nextLine().trim());

        String status;
        switch (choice) {
            case 1: status = "PREPARING"; break;
            case 2: status = "SERVED"; break;
            case 3: status = "PAID"; break;
            default: System.out.println("Invalid choice."); return;
        }

        if (orderDAO.updateOrderStatus(orderId, status)) {
            System.out.println("Order status updated to " + status);
        } else {
            System.out.println("Failed to update status.");
        }
    }

    private void cancelOrder() {
        System.out.print("\nEnter Order ID to cancel: ");
        int orderId = Integer.parseInt(scanner.nextLine().trim());
        if (orderDAO.cancelOrder(orderId)) {
            System.out.println("Order cancelled successfully.");
        } else {
            System.out.println("Failed to cancel order.");
        }
    }
}