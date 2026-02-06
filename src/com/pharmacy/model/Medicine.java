package com.pharmacy.model;

import java.time.LocalDate;

public class Medicine {
    private int id;
    private String name;
    private String brand;
    private String category;
    private int quantity;
    private double unitPrice;
    private LocalDate expiryDate;
    private int supplierId;
    private String supplierName; // For display purposes

    public Medicine(int id, String name, String brand, String category, int quantity, double unitPrice, LocalDate expiryDate, int supplierId) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.expiryDate = expiryDate;
        this.supplierId = supplierId;
    }

    // Constructor with Supplier Name for TableView
    public Medicine(int id, String name, String brand, String category, int quantity, double unitPrice, LocalDate expiryDate, int supplierId, String supplierName) {
        this(id, name, brand, category, quantity, unitPrice, expiryDate, supplierId);
        this.supplierName = supplierName;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getSupplierId() { return supplierId; }
    public String getSupplierName() { return supplierName; }
}
