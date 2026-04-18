package dao;

import model.Staff;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class StaffDAO {

    public boolean addStaff(Staff staff) {
        String sql = "INSERT INTO staff (name, phone, role) VALUES (?, ?, ?)";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, staff.getName());
            stmt.setString(2, staff.getPhone());
            stmt.setString(3, staff.getRole());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding staff: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Staff> getAllStaff() {
        ArrayList<Staff> staffList = new ArrayList<>();
        String sql = "SELECT * FROM staff";
        try {
            Statement stmt = DBConnection.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                staffList.add(new Staff(
                        rs.getInt("staff_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("role")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching staff: " + e.getMessage());
        }
        return staffList;
    }

    public Staff getStaffById(int id) {
        String sql = "SELECT * FROM staff WHERE staff_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Staff(
                        rs.getInt("staff_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("role")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error fetching staff: " + e.getMessage());
        }
        return null;
    }

    public boolean updateStaff(Staff staff) {
        String sql = "UPDATE staff SET name = ?, phone = ?, role = ? WHERE staff_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setString(1, staff.getName());
            stmt.setString(2, staff.getPhone());
            stmt.setString(3, staff.getRole());
            stmt.setInt(4, staff.getId());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating staff: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStaff(int id) {
        String sql = "DELETE FROM staff WHERE staff_id = ?";
        try {
            PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting staff: " + e.getMessage());
            return false;
        }
    }
}