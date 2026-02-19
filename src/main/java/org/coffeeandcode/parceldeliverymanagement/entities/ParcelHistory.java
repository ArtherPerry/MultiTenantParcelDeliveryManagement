package org.coffeeandcode.parceldeliverymanagement.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parcel_histories", indexes = {
        @Index(name = "idx_parcel_history", columnList = "parcel_id, created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParcelHistory extends BaseEntity {

    // Link to the main Parcel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcel_id", nullable = false)
    private Parcel parcel;

    // The status at this specific moment
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParcelStatus status;

    // Description for the customer (e.g., "Arrived at Sorting Hub")
    @Column(nullable = false)
    private String description;

    // Internal notes for staff (e.g., "Gate was locked, called twice")
    @Column(columnDefinition = "TEXT")
    private String remark;

    // The Staff member who updated this status (Rider or Admin)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by_staff_id")
    private Staff updatedBy;

    // BaseEntity already provides 'created_at' which serves as the timestamp
}