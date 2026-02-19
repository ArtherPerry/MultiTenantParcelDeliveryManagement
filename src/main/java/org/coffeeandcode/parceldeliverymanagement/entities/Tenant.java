package org.coffeeandcode.parceldeliverymanagement.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant {

    @Id
    @Column(name = "tenant_id", nullable = false, unique = true)
    private String tenantId; // e.g., "fast-track", "quick-ship"

    @Column(nullable = false)
    private String companyName;

    private String domain; // For identifying tenant by URL subdomain later

    private boolean active;
}
