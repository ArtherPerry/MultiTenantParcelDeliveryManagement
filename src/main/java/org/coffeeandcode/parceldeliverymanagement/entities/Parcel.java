package org.coffeeandcode.parceldeliverymanagement.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "parcels", indexes = {
        @Index(name = "idx_tracking", columnList = "trackingNumber"),
        @Index(name = "idx_barcode", columnList = "barcode"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_tenant_tracking", columnList = "tenant_id, trackingNumber", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Parcel extends BaseEntity {

    // ==========================================
    // 1. Identification
    // ==========================================
    @Column(nullable = false, unique = true, length = 50)
    private String trackingNumber; // Human-readable (e.g., T-2023-0001)

    @Column(unique = true, length = 100)
    private String barcode; // Scannable (e.g., ||| || |||)

    // ==========================================
    // 2. Relationships (The "Who")
    // ==========================================

    // The Sender (Shop/Merchant)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "merchant_id", nullable = false)
    private Merchant merchant;

    // The Pricing Zone (determines base delivery charge)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "township_id", nullable = false)
    private Township township;

    // The Assigned Rider (Links to HR Staff table)
    // Can be null if status is PENDING (at warehouse)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_rider_id")
    private Staff assignedRider;

    // ==========================================
    // 3. Receiver Information (Snapshot)
    // ==========================================
    @Column(nullable = false)
    private String receiverName;

    @Column(nullable = false, length = 20)
    private String receiverPhone;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String receiverAddress;

    // ==========================================
    // 4. Financials (The "How Much")
    // ==========================================

    // A. Cost of the item itself (COD amount to collect for Merchant)
    @Column(nullable = false)
    private BigDecimal productAmount;

    // B. Delivery Fee (Auto-filled from Township, but editable)
    @Column(nullable = false)
    private BigDecimal deliveryCharge;

    // C. Extra fees (e.g., Heavy weight, Fragile, Waiting fee)
    private BigDecimal extraCharge;

    // D. Merchant Subsidy (Amount the sender already paid/absorbs)
    // If merchant pays 100% shipping, this equals deliveryCharge + extraCharge
    private BigDecimal merchantPaidAmount;

    // E. TOTAL to collect from Receiver
    // Formula: (productAmount + deliveryCharge + extraCharge) - merchantPaidAmount
    @Column(nullable = false)
    private BigDecimal totalCollectionAmount;

    // ==========================================
    // 5. Package Details
    // ==========================================
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParcelSize parcelSize; // SMALL, MEDIUM, LARGE, BULKY

    private Double weight; // in kg (optional if size is standard)

    @Column(columnDefinition = "TEXT")
    private String deliveryNote; // e.g., "Fragile", "Call before arriving"

    // ==========================================
    // 6. Tracking & Status
    // ==========================================
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParcelStatus status;

    // Count how many times delivery failed
    private int attemptCount;

    // ==========================================
    // 7. Scheduling
    // ==========================================
    private LocalDate pickupDate;   // When Merchant wants it picked up
    private LocalDate deliveryDate; // When it was actually delivered/Scheduled

    // ==========================================
    // 8. Inter-Tenant Transfer Logic
    // ==========================================

    // Who created this parcel originally? (e.g., "Yangon-Branch")
    // This allows the Origin Branch to keep tracking it even after transfer.
    @Column(name = "origin_tenant_id", updatable = false)
    private String originTenantId;

    // If we are currently transferring, where is it going?
    // This acts as a "Gate Pass". If set, it means it's in transit between branches.
    @Column(name = "target_tenant_id")
    private String targetTenantId;

    // To flag that this is an "Incoming" or "Transferred" parcel
    private boolean isTransferred;

    // Helper method to ensure data integrity before saving
    @PrePersist
    @PreUpdate
    public void calculateTotal() {
        BigDecimal product = productAmount == null ? BigDecimal.ZERO : productAmount;
        BigDecimal delivery = deliveryCharge == null ? BigDecimal.ZERO : deliveryCharge;
        BigDecimal extra = extraCharge == null ? BigDecimal.ZERO : extraCharge;
        BigDecimal paid = merchantPaidAmount == null ? BigDecimal.ZERO : merchantPaidAmount;

        // Total to Collect = (Product + Delivery + Extra) - What Merchant Paid
        this.totalCollectionAmount = product.add(delivery).add(extra).subtract(paid);

        // Safety check: Cannot collect negative amount
        if (this.totalCollectionAmount.compareTo(BigDecimal.ZERO) < 0) {
            this.totalCollectionAmount = BigDecimal.ZERO;
        }
    }
}