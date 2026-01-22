package com.wipro.phms.main;

import java.util.ArrayList;
import java.util.Scanner;
import com.wipro.phms.entity.*;
import com.wipro.phms.service.PharmacyService;
import com.wipro.phms.util.*;

public class Main {
    public static void main(String[] args) {
        // Initialize customers
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer("C001", "Ravi Kumar", "9876543210"));
        customers.add(new Customer("C002", "Priya Nair", "9123456780"));

        // Initialize medicines
        ArrayList<Medicine> medicines = new ArrayList<>();
        medicines.add(new Medicine("M101", "Paracetamol 650mg", 25.0, 50, "2025-12-30", false));
        medicines.add(new Medicine("M102", "Amoxicillin 500mg", 120.0, 20, "2024-05-20", true));
        medicines.add(new Medicine("M103", "Cough Syrup", 80.0, 0, "2026-01-15", false));

        ArrayList<Purchase> purchases = new ArrayList<>();
        PharmacyService service = new PharmacyService(customers, medicines, purchases);

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- Pharmacy Management System ---");
            System.out.println("1. Show Medicines");
            System.out.println("2. Make Purchase");
            System.out.println("3. Show Purchase History");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Medicines ---");
                    for (Medicine m : medicines) {
                        System.out.println("ID: " + m.getMedicineId() +
                                ", Name: " + m.getName() +
                                ", Price: Rs." + m.getPrice() +
                                ", Stock: " + m.getQuantityAvailable() +
                                ", Expiry: " + m.getExpiryDate() +
                                ", Prescription Required: " + (m.isPrescriptionRequired() ? "Yes" : "No"));
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter Customer ID: ");
                        String customerId = sc.nextLine();
                        System.out.print("Enter Medicine ID: ");
                        String medicineId = sc.nextLine();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();

                        Purchase p = service.createPurchase(customerId, medicineId, qty);
                        System.out.println("Purchase Successful! ID: " + p.getPurchaseId() + ", Total: Rs." + p.getTotalAmount());
                    } catch (InvalidCustomerException | MedicineNotAvailableException | PurchaseException e) {
                        System.out.println("Error: " + e.toString());
                    } catch (Exception ex) {
                        System.out.println("Unexpected Error: " + ex);
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    String customerId = sc.nextLine();
                    service.printPurchaseHistory(customerId);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}
