package com.wipro.phms.service;

import com.wipro.phms.entity.*;
import com.wipro.phms.util.*;
import java.util.ArrayList;
import java.time.LocalDate;

public class PharmacyService {
    private ArrayList<Customer> customers;
    private ArrayList<Medicine> medicines;
    private ArrayList<Purchase> purchases;

    public PharmacyService(ArrayList<Customer> customers, ArrayList<Medicine> medicines, ArrayList<Purchase> purchases) {
        this.customers = customers;
        this.medicines = medicines;
        this.purchases = purchases;
    }

    public boolean validateCustomer(String customerId) throws InvalidCustomerException {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) return true;
        }
        throw new InvalidCustomerException();
    }

    public Medicine validateMedicine(String medicineId, int qty) throws MedicineNotAvailableException {
        for (Medicine m : medicines) {
            if (m.getMedicineId().equals(medicineId)) {
                LocalDate expiry = LocalDate.parse(m.getExpiryDate());
                if (expiry.isBefore(LocalDate.now()) || m.getQuantityAvailable() < qty) {
                    throw new MedicineNotAvailableException();
                }
                return m;
            }
        }
        throw new MedicineNotAvailableException();
    }

    public Purchase createPurchase(String customerId, String medicineId, int qty) throws Exception {
        
        validateCustomer(customerId);

      
        Medicine m = validateMedicine(medicineId, qty);

        
        m.setQuantityAvailable(m.getQuantityAvailable() - qty);

     
        double total = m.getPrice() * qty;

     
        String purchaseId = "P" + (purchases.size() + 1);

        
        Purchase p = new Purchase(purchaseId, customerId, medicineId, qty, total);
        purchases.add(p);
        return p;
    }

    public void printPurchaseHistory(String customerId) {
        System.out.println("\n--- Purchase History for " + customerId + " ---");
        boolean found = false;
        for (Purchase p : purchases) {
            if (p.getCustomerId().equals(customerId)) {
                System.out.println("Purchase ID: " + p.getPurchaseId() +
                        ", Medicine ID: " + p.getMedicineId() +
                        ", Quantity: " + p.getQuantity() +
                        ", Total: Rs." + p.getTotalAmount());
                found = true;
            }
        }
        if (!found) System.out.println("No purchases found.");
    }
}
