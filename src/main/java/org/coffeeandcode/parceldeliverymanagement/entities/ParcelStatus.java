package org.coffeeandcode.parceldeliverymanagement.entities;

public enum ParcelStatus {
    PENDING,            // Created, waiting for pickup
    PICKED_UP,          // Rider collected from Merchant
    AT_WAREHOUSE,       // Sorted/Stored
    IN_TRANSIT,         // With Rider, on way to Receiver
    DELIVERED,          // Success
    FAILED_ATTEMPT,     // Receiver not home (increase attemptCount)
    CANCELLED,          // Order cancelled
    RETURNED_TO_MERCHANT // Final state after too many fails
}