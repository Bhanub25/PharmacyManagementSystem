package com.wipro.phms.entity;

public class Purchase {
    private String purchaseId;
    private String customerId;
    private String medicineId;
    private int quantity;
    private double totalAmount;

    public Purchase(String purchaseId, String customerId, String medicineId, int quantity, double totalAmount) {
        this.purchaseId = purchaseId;
        this.customerId = customerId;
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    // Getters & Setters
    public String getPurchaseId() { return purchaseId; }
    public String getCustomerId() { return customerId; }
    public String getMedicineId() { return medicineId; }
    public int getQuantity() { return quantity; }
    public double getTotalAmount() { return totalAmount; }
}