package ui;

import dao.StaffDAO;
import model.Staff;

import java.util.ArrayList;
import java.util.Scanner;

public class StaffUI {
    private StaffDAO staffDAO = new StaffDAO();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== STAFF MANAGEMENT =====");
            System.out.println("1. Add Staff");
            System.out.println("2. View All Staff");
            System.out.println("3. Update Staff");
            System.out.println("4. Delete Staff");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addStaff(); break;
                case 2: viewAllStaff(); break;
                case 3: updateStaff(); break;
                case 4: deleteStaff(); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private void addStaff() {
        System.out.println("\n-- Add Staff --");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Role (CHEF/WAITER): ");
        String role = scanner.nextLine().trim().toUpperCase();

        if (name.isEmpty() || phone.isEmpty() || (!role.equals("CHEF") && !role.equals("WAITER"))) {
            System.out.println("Invalid input. Role must be CHEF or WAITER.");
            return;
        }

        Staff staff = new Staff(0, name, phone, role);
        if (staffDAO.addStaff(staff)) {
            System.out.println("Staff added successfully!");
        } else {
            System.out.println("Failed to add staff.");
        }
    }

    private void viewAllStaff() {
        ArrayList<Staff> staffList = staffDAO.getAllStaff();
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }
        System.out.println("\n-- All Staff --");
        for (Staff s : staffList) {
            System.out.println(s);
        }
    }

    private void updateStaff() {
        System.out.print("\nEnter Staff ID to update: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Staff staff = staffDAO.getStaffById(id);
        if (staff == null) {
            System.out.println("Staff not found.");
            return;
        }
        System.out.println("Current details: " + staff);
        System.out.print("New Name (" + staff.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New Phone (" + staff.getPhone() + "): ");
        String phone = scanner.nextLine().trim();
        System.out.print("New Role (" + staff.getRole() + ") (CHEF/WAITER): ");
        String role = scanner.nextLine().trim().toUpperCase();

        if (!name.isEmpty()) staff.setName(name);
        if (!phone.isEmpty()) staff.setPhone(phone);
        if (!role.isEmpty()) staff.setRole(role);

        if (staffDAO.updateStaff(staff)) {
            System.out.println("Staff updated successfully!");
        } else {
            System.out.println("Failed to update staff.");
        }
    }

    private void deleteStaff() {
        System.out.print("\nEnter Staff ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        if (staffDAO.deleteStaff(id)) {
            System.out.println("Staff deleted successfully!");
        } else {
            System.out.println("Failed to delete staff.");
        }
    }
}