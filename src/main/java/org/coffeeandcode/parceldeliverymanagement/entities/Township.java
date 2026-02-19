package org.coffeeandcode.parceldeliverymanagement.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "townships")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Township extends BaseEntity {

    @Column(nullable = false)
    private String name; // e.g., "Sanchaung", "Hledan"

    @Column(nullable = false)
    private String city; // e.g., "Yangon"

    @Column(nullable = false)
    private BigDecimal baseDeliveryCharge; // The preset price

    private boolean active;
}