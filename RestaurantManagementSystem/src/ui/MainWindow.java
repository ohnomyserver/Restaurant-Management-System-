package ui;

import javax.swing.*;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private CustomerPanel customerPanel;
    private MenuItemPanel menuItemPanel;
    private OrderPanel orderPanel;
    private StaffPanel staffPanel;

    public MainWindow() {
        setTitle("Restaurant Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        tabbedPane = new JTabbedPane();

        customerPanel = new CustomerPanel();
        menuItemPanel = new MenuItemPanel();
        orderPanel = new OrderPanel();
        staffPanel = new StaffPanel();

        tabbedPane.addTab("Customers", customerPanel);
        tabbedPane.addTab("Menu", menuItemPanel);
        tabbedPane.addTab("Orders", orderPanel);
        tabbedPane.addTab("Staff", staffPanel);

        add(tabbedPane);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow());
    }
}