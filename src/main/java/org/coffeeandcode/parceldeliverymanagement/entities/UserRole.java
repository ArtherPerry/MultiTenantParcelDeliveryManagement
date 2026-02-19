package org.coffeeandcode.parceldeliverymanagement.entities;

public enum UserRole {
    SYSTEM_ADMIN, // Super user
    TENANT_ADMIN, // Manager of a specific delivery company
    STAFF,        // Data entry
    COURIER       // Driver
}
