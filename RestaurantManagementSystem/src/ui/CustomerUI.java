package ui;

import dao.CustomerDAO;
import model.Customer;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerUI {
    private CustomerDAO customerDAO = new CustomerDAO();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== CUSTOMER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Search Customer by Name");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addCustomer(); break;
                case 2: viewAllCustomers(); break;
                case 3: updateCustomer(); break;
                case 4: deleteCustomer(); break;
                case 5: searchCustomer(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private void addCustomer() {
        System.out.println("\n-- Add Customer --");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Name and phone cannot be empty.");
            return;
        }

        Customer customer = new Customer(0, name, phone, email);
        if (customerDAO.addCustomer(customer)) {
            System.out.println("Customer added successfully!");
        } else {
            System.out.println("Failed to add customer. Phone may already exist.");
        }
    }

    private void viewAllCustomers() {
        ArrayList<Customer> customers = customerDAO.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.println("\n-- All Customers --");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    private void updateCustomer() {
        System.out.print("\nEnter Customer ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Customer customer = customerDAO.getCustomerById(id);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }
        System.out.println("Current details: " + customer);
        System.out.print("New Name (" + customer.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New Phone (" + customer.getPhone() + "): ");
        String phone = scanner.nextLine().trim();
        System.out.print("New Email (" + customer.getEmail() + "): ");
        String email = scanner.nextLine().trim();

        if (!name.isEmpty()) customer.setName(name);
        if (!phone.isEmpty()) customer.setPhone(phone);
        if (!email.isEmpty()) customer.setEmail(email);

        if (customerDAO.updateCustomer(customer)) {
            System.out.println("Customer updated successfully!");
        } else {
            System.out.println("Failed to update customer.");
        }
    }

    private void deleteCustomer() {
        System.out.print("\nEnter Customer ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        if (customerDAO.deleteCustomer(id)) {
            System.out.println("Customer deleted successfully!");
        } else {
            System.out.println("Failed to delete customer.");
        }
    }

    private void searchCustomer() {
        System.out.print("\nEnter name to search: ");
        String name = scanner.nextLine().trim();
        ArrayList<Customer> results = customerDAO.searchCustomerByName(name);
        if (results.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : results) {
            System.out.println(c);
        }
    }
}