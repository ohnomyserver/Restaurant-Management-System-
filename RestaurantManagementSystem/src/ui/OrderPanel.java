package ui;

import dao.CustomerDAO;
import dao.MenuItemDAO;
import dao.OrderDAO;
import dao.OrderItemDAO;
import model.*;
import model.MenuItem;
import model.FoodItem;
import model.Beverage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class OrderPanel extends JPanel {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();
    private MenuItemDAO menuItemDAO = new MenuItemDAO();
    private CustomerDAO customerDAO = new CustomerDAO();
    private JTable ordersTable, itemsTable;
    private JSpinner customerIdSpinner, tableSpinner, quantitySpinner, itemIdSpinner;
    private JButton placeBtn, viewBtn, updateStatusBtn, cancelBtn, addItemBtn, refreshBtn;
    private int selectedOrderId = -1;

    public OrderPanel() {
        setLayout(new BorderLayout());

        // Top panel - Place Order
        JPanel placePanel = new JPanel(new GridLayout(3, 2, 10, 10));
        placePanel.setBorder(BorderFactory.createTitledBorder("Place New Order"));
        placePanel.add(new JLabel("Customer ID:"));
        customerIdSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        placePanel.add(customerIdSpinner);
        placePanel.add(new JLabel("Table Number:"));
        tableSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        placePanel.add(tableSpinner);
        placeBtn = new JButton("Place Order");
        placePanel.add(placeBtn);

        // Middle panel - Add Items
        JPanel itemPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        itemPanel.setBorder(BorderFactory.createTitledBorder("Add Items to Order"));
        itemPanel.add(new JLabel("Item ID:"));
        itemIdSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        itemPanel.add(itemIdSpinner);
        itemPanel.add(new JLabel("Quantity:"));
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        itemPanel.add(quantitySpinner);
        addItemBtn = new JButton("Add Item");
        itemPanel.add(addItemBtn);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        viewBtn = new JButton("View Selected Order");
        updateStatusBtn = new JButton("Update Status");
        cancelBtn = new JButton("Cancel Order");
        refreshBtn = new JButton("Refresh");
        buttonPanel.add(viewBtn);
        buttonPanel.add(updateStatusBtn);
        buttonPanel.add(cancelBtn);
        buttonPanel.add(refreshBtn);

        // Orders table
        ordersTable = new JTable();
        JScrollPane ordersScroll = new JScrollPane(ordersTable);

        // Items table
        itemsTable = new JTable();
        JScrollPane itemsScroll = new JScrollPane(itemsTable);

        // Layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(placePanel, BorderLayout.NORTH);
        topPanel.add(itemPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.add(ordersScroll);
        centerPanel.add(itemsScroll);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // Listeners
        placeBtn.addActionListener(e -> placeOrder());
        addItemBtn.addActionListener(e -> addItem());
        viewBtn.addActionListener(e -> viewOrderDetails());
        updateStatusBtn.addActionListener(e -> updateStatus());
        cancelBtn.addActionListener(e -> cancelOrder());
        refreshBtn.addActionListener(e -> loadOrders());

        ordersTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = ordersTable.getSelectedRow();
                if (row >= 0) {
                    selectedOrderId = (int) ordersTable.getValueAt(row, 0);
                    loadOrderItems();
                }
            }
        });

        loadOrders();
    }

    private void loadOrders() {
        ArrayList<Order> orders = orderDAO.getAllOrders();
        String[] columns = {"ID", "Customer ID", "Table", "Status", "Date"};
        Object[][] data = new Object[orders.size()][5];
        for (int i = 0; i < orders.size(); i++) {
            Order o = orders.get(i);
            data[i] = new Object[]{o.getOrderId(), o.getCustomerId(), o.getTableNumber(), o.getStatus(), o.getCreatedAt()};
        }
        ordersTable.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }

    private void placeOrder() {
        int customerId = (int) customerIdSpinner.getValue();
        int tableNumber = (int) tableSpinner.getValue();

        if (customerDAO.getCustomerById(customerId) == null) {
            JOptionPane.showMessageDialog(this, "Customer not found");
            return;
        }

        Order order = new Order(0, customerId, tableNumber, "PENDING", "");
        int orderId = orderDAO.placeOrder(order);
        if (orderId != -1) {
            JOptionPane.showMessageDialog(this, "Order " + orderId + " placed!");
            selectedOrderId = orderId;
            loadOrders();
        }
    }

    private void addItem() {
        if (selectedOrderId == -1) {
            JOptionPane.showMessageDialog(this, "Place an order first");
            return;
        }
        int itemId = (int) itemIdSpinner.getValue();
        int quantity = (int) quantitySpinner.getValue();

        MenuItem item = menuItemDAO.getMenuItemById(itemId);
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Item not found");
            return;
        }

        if (orderItemDAO.addOrderItem(selectedOrderId, item, quantity)) {
            JOptionPane.showMessageDialog(this, "Item added to order");
            loadOrderItems();
        }
    }

    private void loadOrderItems() {
        ArrayList<OrderItem> items = orderItemDAO.getItemsByOrderId(selectedOrderId);
        String[] columns = {"Item ID", "Name", "Qty", "Price", "Subtotal"};
        Object[][] data = new Object[items.size()][5];
        for (int i = 0; i < items.size(); i++) {
            OrderItem oi = items.get(i);
            data[i] = new Object[]{oi.getMenuItem().getItemId(), oi.getMenuItem().getName(), oi.getQuantity(), oi.getUnitPrice(), oi.getSubtotal()};
        }
        itemsTable.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }

    private void viewOrderDetails() {
        if (selectedOrderId == -1) {
            JOptionPane.showMessageDialog(this, "Select an order");
            return;
        }
        Order order = orderDAO.getOrderById(selectedOrderId);
        ArrayList<OrderItem> items = orderItemDAO.getItemsByOrderId(selectedOrderId);
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        JOptionPane.showMessageDialog(this, "Order ID: " + order.getOrderId() +
                "\nCustomer: " + order.getCustomerId() +
                "\nTable: " + order.getTableNumber() +
                "\nStatus: " + order.getStatus() +
                "\nTotal: Rs." + total);
    }

    private void updateStatus() {
        if (selectedOrderId == -1) {
            JOptionPane.showMessageDialog(this, "Select an order");
            return;
        }
        String[] statuses = {"PREPARING", "SERVED", "PAID"};
        String status = (String) JOptionPane.showInputDialog(this, "Select status:", "Update Status",
                JOptionPane.PLAIN_MESSAGE, null, statuses, "PREPARING");
        if (status != null && orderDAO.updateOrderStatus(selectedOrderId, status)) {
            JOptionPane.showMessageDialog(this, "Status updated!");
            loadOrders();
        }
    }

    private void cancelOrder() {
        if (selectedOrderId == -1) {
            JOptionPane.showMessageDialog(this, "Select an order");
            return;
        }
        if (orderDAO.cancelOrder(selectedOrderId)) {
            JOptionPane.showMessageDialog(this, "Order cancelled!");
            loadOrders();
        }
    }
}