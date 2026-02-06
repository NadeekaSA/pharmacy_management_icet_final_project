package com.pharmacy.model;

public class Supplier {
    private int id;
    private String name;
    private String contactNo;
    private String email;
    private String address;

    public Supplier(int id, String name, String contactNo, String email, String address) {
        this.id = id;
        this.name = name;
        this.contactNo = contactNo;
        this.email = email;
        this.address = address;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    
    @Override
    public String toString() {
        return name; // Useful for ComboBox
    }
}
