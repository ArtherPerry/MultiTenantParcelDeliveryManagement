package org.coffeeandcode.parceldeliverymanagement.entities;

public enum TransferStatus {
    PENDING,    // Yangon sent it, Mandalay hasn't scanned it yet
    COMPLETED,  // Mandalay scanned and accepted it
    REJECTED    // Mandalay refused (e.g., wrong sorting)
}
