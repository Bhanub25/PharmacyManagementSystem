package com.wipro.phms.entity;

public class Customer {
    private String customerId;
    private String customerName;
    private String contactNumber;

    public Customer(String id, String name, String contact) {
        this.customerId = id;
        this.customerName = name;
        this.contactNumber = contact;
    }

    // Getters & Setters
    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getContactNumber() { return contactNumber; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}