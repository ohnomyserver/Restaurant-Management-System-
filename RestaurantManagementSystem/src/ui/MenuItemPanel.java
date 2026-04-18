package ui;

import dao.MenuItemDAO;
import model.MenuItem;
import model.MenuItem;
import model.FoodItem;
import model.Beverage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MenuItemPanel extends JPanel {
    private MenuItemDAO menuItemDAO = new MenuItemDAO();
    private JTable table;
    private JTextField nameField, priceField;
    private JComboBox<String> categoryCombo;
    private JCheckBox availableCheck;
    private JButton addBtn, updateBtn, deleteBtn, refreshBtn, searchBtn;
    private int selectedItemId = -1;

    public MenuItemPanel() {
        setLayout(new BorderLayout());

        // Top panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Update Menu Item"));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Category:"));
        categoryCombo = new JComboBox<>(new String[]{"FOOD", "BEVERAGE"});
        inputPanel.add(categoryCombo);
        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Available:"));
        availableCheck = new JCheckBox("Yes", true);
        inputPanel.add(availableCheck);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addBtn = new JButton("Add");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        refreshBtn = new JButton("Refresh");
        searchBtn = new JButton("Search by Category");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(searchBtn);

        inputPanel.add(buttonPanel);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addBtn.addActionListener(e -> addMenuItem());
        updateBtn.addActionListener(e -> updateMenuItem());
        deleteBtn.addActionListener(e -> deleteMenuItem());
        refreshBtn.addActionListener(e -> loadMenuItems());
        searchBtn.addActionListener(e -> searchByCategory());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedItemId = (int) table.getValueAt(row, 0);
                    nameField.setText((String) table.getValueAt(row, 1));
                    categoryCombo.setSelectedItem(table.getValueAt(row, 2));
                    priceField.setText(table.getValueAt(row, 3).toString());
                    availableCheck.setSelected((boolean) table.getValueAt(row, 4));
                }
            }
        });

        loadMenuItems();
    }

    private void loadMenuItems() {
        ArrayList<MenuItem> items = menuItemDAO.getAllMenuItems();
        String[] columns = {"ID", "Name", "Category", "Price", "Available"};
        Object[][] data = new Object[items.size()][5];
        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            data[i] = new Object[]{item.getItemId(), item.getName(), item.getCategory(), item.getPrice(), item.isAvailable()};
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }

    private void addMenuItem() {
        if (nameField.getText().isEmpty() || priceField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Price cannot be empty");
            return;
        }
        String category = (String) categoryCombo.getSelectedItem();
        MenuItem item;
        if (category.equals("FOOD")) {
            item = new model.FoodItem(0, nameField.getText(), Double.parseDouble(priceField.getText()), availableCheck.isSelected());
        } else {
            item = new model.Beverage(0, nameField.getText(), Double.parseDouble(priceField.getText()), availableCheck.isSelected());
        }
        if (menuItemDAO.addMenuItem(item)) {
            JOptionPane.showMessageDialog(this, "Menu item added!");
            clearFields();
            loadMenuItems();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add menu item");
        }
    }

    private void updateMenuItem() {
        if (selectedItemId == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to update");
            return;
        }
        MenuItem item = menuItemDAO.getMenuItemById(selectedItemId);
        item.setName(nameField.getText());
        item.setPrice(Double.parseDouble(priceField.getText()));
        item.setAvailable(availableCheck.isSelected());
        if (menuItemDAO.updateMenuItem(item)) {
            JOptionPane.showMessageDialog(this, "Menu item updated!");
            clearFields();
            loadMenuItems();
        }
    }

    private void deleteMenuItem() {
        if (selectedItemId == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to delete");
            return;
        }
        if (menuItemDAO.deleteMenuItem(selectedItemId)) {
            JOptionPane.showMessageDialog(this, "Menu item deleted!");
            clearFields();
            loadMenuItems();
        }
    }

    private void searchByCategory() {
        String category = JOptionPane.showInputDialog(this, "Enter category (FOOD/BEVERAGE):");
        if (category != null && !category.isEmpty()) {
            ArrayList<MenuItem> results = menuItemDAO.searchByCategory(category);
            String[] columns = {"ID", "Name", "Category", "Price", "Available"};
            Object[][] data = new Object[results.size()][5];
            for (int i = 0; i < results.size(); i++) {
                MenuItem item = results.get(i);
                data[i] = new Object[]{item.getItemId(), item.getName(), item.getCategory(), item.getPrice(), item.isAvailable()};
            }
            table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
        }
    }

    private void clearFields() {
        nameField.setText("");
        priceField.setText("");
        categoryCombo.setSelectedIndex(0);
        availableCheck.setSelected(true);
        selectedItemId = -1;
    }
}