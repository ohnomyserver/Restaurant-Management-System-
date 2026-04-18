package ui;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CustomerPanel extends JPanel {
    private CustomerDAO customerDAO = new CustomerDAO();
    private JTable table;
    private JTextField nameField, phoneField, emailField;
    private JButton addBtn, updateBtn, deleteBtn, refreshBtn, searchBtn;
    private int selectedCustomerId = -1;

    public CustomerPanel() {
        setLayout(new BorderLayout());

        // Top panel for input
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Update Customer"));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        inputPanel.add(emailField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addBtn = new JButton("Add");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        refreshBtn = new JButton("Refresh");
        searchBtn = new JButton("Search");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(searchBtn);

        inputPanel.add(buttonPanel);

        // Table
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Action listeners
        addBtn.addActionListener(e -> addCustomer());
        updateBtn.addActionListener(e -> updateCustomer());
        deleteBtn.addActionListener(e -> deleteCustomer());
        refreshBtn.addActionListener(e -> loadCustomers());
        searchBtn.addActionListener(e -> searchCustomer());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedCustomerId = (int) table.getValueAt(row, 0);
                    nameField.setText((String) table.getValueAt(row, 1));
                    phoneField.setText((String) table.getValueAt(row, 2));
                    emailField.setText((String) table.getValueAt(row, 3));
                }
            }
        });

        loadCustomers();
    }

    private void loadCustomers() {
        ArrayList<Customer> customers = customerDAO.getAllCustomers();
        String[] columns = {"ID", "Name", "Phone", "Email"};
        Object[][] data = new Object[customers.size()][4];
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            data[i] = new Object[]{c.getId(), c.getName(), c.getPhone(), c.getEmail()};
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }

    private void addCustomer() {
        if (nameField.getText().isEmpty() || phoneField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Phone cannot be empty");
            return;
        }
        Customer customer = new Customer(0, nameField.getText(), phoneField.getText(), emailField.getText());
        if (customerDAO.addCustomer(customer)) {
            JOptionPane.showMessageDialog(this, "Customer added successfully!");
            clearFields();
            loadCustomers();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add customer (Phone may already exist)");
        }
    }

    private void updateCustomer() {
        if (selectedCustomerId == -1) {
            JOptionPane.showMessageDialog(this, "Select a customer to update");
            return;
        }
        Customer customer = new Customer(selectedCustomerId, nameField.getText(), phoneField.getText(), emailField.getText());
        if (customerDAO.updateCustomer(customer)) {
            JOptionPane.showMessageDialog(this, "Customer updated successfully!");
            clearFields();
            loadCustomers();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update customer");
        }
    }

    private void deleteCustomer() {
        if (selectedCustomerId == -1) {
            JOptionPane.showMessageDialog(this, "Select a customer to delete");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this customer?");
        if (confirm == JOptionPane.YES_OPTION) {
            if (customerDAO.deleteCustomer(selectedCustomerId)) {
                JOptionPane.showMessageDialog(this, "Customer deleted!");
                clearFields();
                loadCustomers();
            }
        }
    }

    private void searchCustomer() {
        String name = JOptionPane.showInputDialog(this, "Enter customer name to search:");
        if (name != null && !name.isEmpty()) {
            ArrayList<Customer> results = customerDAO.searchCustomerByName(name);
            String[] columns = {"ID", "Name", "Phone", "Email"};
            Object[][] data = new Object[results.size()][4];
            for (int i = 0; i < results.size(); i++) {
                Customer c = results.get(i);
                data[i] = new Object[]{c.getId(), c.getName(), c.getPhone(), c.getEmail()};
            }
            table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        selectedCustomerId = -1;
    }
}