package ui;

import dao.StaffDAO;
import model.Staff;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StaffPanel extends JPanel {
    private StaffDAO staffDAO = new StaffDAO();
    private JTable table;
    private JTextField nameField, phoneField;
    private JComboBox<String> roleCombo;
    private JButton addBtn, updateBtn, deleteBtn, refreshBtn;
    private int selectedStaffId = -1;

    public StaffPanel() {
        setLayout(new BorderLayout());

        // Top panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Update Staff"));
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Role:"));
        roleCombo = new JComboBox<>(new String[]{"CHEF", "WAITER"});
        inputPanel.add(roleCombo);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addBtn = new JButton("Add");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        refreshBtn = new JButton("Refresh");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);

        inputPanel.add(buttonPanel);

        // Table
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Listeners
        addBtn.addActionListener(e -> addStaff());
        updateBtn.addActionListener(e -> updateStaff());
        deleteBtn.addActionListener(e -> deleteStaff());
        refreshBtn.addActionListener(e -> loadStaff());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedStaffId = (int) table.getValueAt(row, 0);
                    nameField.setText((String) table.getValueAt(row, 1));
                    phoneField.setText((String) table.getValueAt(row, 2));
                    roleCombo.setSelectedItem(table.getValueAt(row, 3));
                }
            }
        });

        loadStaff();
    }

    private void loadStaff() {
        ArrayList<Staff> staffList = staffDAO.getAllStaff();
        String[] columns = {"ID", "Name", "Phone", "Role"};
        Object[][] data = new Object[staffList.size()][4];
        for (int i = 0; i < staffList.size(); i++) {
            Staff s = staffList.get(i);
            data[i] = new Object[]{s.getId(), s.getName(), s.getPhone(), s.getRole()};
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
    }

    private void addStaff() {
        if (nameField.getText().isEmpty() || phoneField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Phone cannot be empty");
            return;
        }
        Staff staff = new Staff(0, nameField.getText(), phoneField.getText(), (String) roleCombo.getSelectedItem());
        if (staffDAO.addStaff(staff)) {
            JOptionPane.showMessageDialog(this, "Staff added!");
            clearFields();
            loadStaff();
        }
    }

    private void updateStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Select staff to update");
            return;
        }
        Staff staff = new Staff(selectedStaffId, nameField.getText(), phoneField.getText(), (String) roleCombo.getSelectedItem());
        if (staffDAO.updateStaff(staff)) {
            JOptionPane.showMessageDialog(this, "Staff updated!");
            clearFields();
            loadStaff();
        }
    }

    private void deleteStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Select staff to delete");
            return;
        }
        if (staffDAO.deleteStaff(selectedStaffId)) {
            JOptionPane.showMessageDialog(this, "Staff deleted!");
            clearFields();
            loadStaff();
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        roleCombo.setSelectedIndex(0);
        selectedStaffId = -1;
    }
}