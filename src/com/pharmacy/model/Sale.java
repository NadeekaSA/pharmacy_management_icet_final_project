package com.pharmacy.model;

import java.time.LocalDateTime;

public class Sale {
    private int id;
    private String invoiceNo;
    private int userId;
    private LocalDateTime saleDate;
    private double totalAmount;

    public Sale(int id, String invoiceNo, int userId, LocalDateTime saleDate, double totalAmount) {
        this.id = id;
        this.invoiceNo = invoiceNo;
        this.userId = userId;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
