package com.pharmacy.model;

public class SaleItem {
    private int id;
    private int saleId;
    private int medicineId;
    private String medicineName; // For display
    private int quantity;
    private double subtotal;

    public SaleItem(int id, int saleId, int medicineId, int quantity, double subtotal) {
        this.id = id;
        this.saleId = saleId;
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    // Constructor for Cart Display
    public SaleItem(int medicineId, String medicineName, int quantity, double subtotal) {
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getSaleId() {
        return saleId;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
