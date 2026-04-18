import ui.CustomerUI;
import ui.MenuItemUI;
import ui.OrderUI;
import ui.StaffUI;
import util.DBConnection;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerUI customerUI = new CustomerUI();
        MenuItemUI menuItemUI = new MenuItemUI();
        OrderUI orderUI = new OrderUI();
        StaffUI staffUI = new StaffUI();

        int choice;
        do {
            System.out.println("\n");
            System.out.println("  RESTAURANT MANAGEMENT SYSTEM");
            System.out.println("\n");
            System.out.println("1. Customer Management");
            System.out.println("2. Menu Management");
            System.out.println("3. Order Management");
            System.out.println("4. Staff Management");
            System.out.println("0. Exit");
            System.out.println("\n");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: customerUI.showMenu(); break;
                case 2: menuItemUI.showMenu(); break;
                case 3: orderUI.showMenu(); break;
                case 4: staffUI.showMenu(); break;
                case 0:
                    DBConnection.closeConnection();
                    System.out.println("Goodbye!");
                    break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}