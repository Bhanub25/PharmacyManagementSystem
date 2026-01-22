package com.wipro.phms.entity;

public class Medicine {
    private String medicineId;
    private String name;
    private double price;
    private int quantityAvailable;
    private String expiryDate; // YYYY-MM-DD
    private boolean prescriptionRequired;

    public Medicine(String id, String name, double price, int qty, String expiry, boolean prescriptionRequired) {
        this.medicineId = id;
        this.name = name;
        this.price = price;
        this.quantityAvailable = qty;
        this.expiryDate = expiry;
        this.prescriptionRequired = prescriptionRequired;
    }

    // Getters & Setters
    public String getMedicineId() { return medicineId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantityAvailable() { return quantityAvailable; }
    public String getExpiryDate() { return expiryDate; }
    public boolean isPrescriptionRequired() { return prescriptionRequired; }

    public void setQuantityAvailable(int quantityAvailable) { this.quantityAvailable = quantityAvailable; }
}
