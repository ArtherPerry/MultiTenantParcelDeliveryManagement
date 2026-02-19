package org.coffeeandcode.parceldeliverymanagement.entities;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfer_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferLog extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcel_id", nullable = false)
    private Parcel parcel;

    @Column(nullable = false)
    private String fromTenantId; // e.g., "YANGON"

    @Column(nullable = false)
    private String toTenantId;   // e.g., "MANDALAY"

    // Who initiated the transfer? (Staff from Yangon)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_staff_id")
    private Staff sender;

    // Who accepted the transfer? (Staff from Mandalay)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_staff_id")
    private Staff receiver;

    private LocalDateTime sentAt;
    private LocalDateTime receivedAt;

    @Enumerated(EnumType.STRING)
    private TransferStatus status; // PENDING, COMPLETED, REJECTED
}