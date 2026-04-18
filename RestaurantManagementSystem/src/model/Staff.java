package model;

public class Staff extends Person {
    private String role;

    public Staff(int id, String name, String phone, String role) {
        super(id, name, phone);
        this.role = role;
    }

    public void setRole(String role) { this.role = role; }

    @Override
    public String getRole() { return role; }

    @Override
    public String toString() {
        return super.toString() + " | Role: " + role;
    }
}