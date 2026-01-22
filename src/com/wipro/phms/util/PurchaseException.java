package com.wipro.phms.util;

public class PurchaseException extends Exception {

    @Override
    public String toString() {
        return "PurchaseException: Purchase operation failed due to invalid data.";
    }
}
