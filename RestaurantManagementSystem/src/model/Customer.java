package model;

public class Customer extends Person {
    private String email;

    public Customer(int id, String name, String phone, String email) {
        super(id, name, phone);
        this.email = email;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String getRole() { return "CUSTOMER"; }

    @Override
    public String toString() {
        return super.toString() + " | Email: " + email;
    }
}