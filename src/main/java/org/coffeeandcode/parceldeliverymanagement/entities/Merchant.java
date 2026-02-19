package org.coffeeandcode.parceldeliverymanagement.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "merchants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Merchant extends BaseEntity {

    @Column(nullable = false)
    private String name; // Shop Name

    @Column(nullable = false)
    private String primaryPhone;

    private String secondaryPhone;

    @Column(columnDefinition = "TEXT")
    private String address; // Pickup Address

    private String email;

    // Auto-generate a code for the merchant (e.g., MER-001)
    @Column(unique = true)
    private String merchantCode;
}