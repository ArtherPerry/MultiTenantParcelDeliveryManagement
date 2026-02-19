package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, String> { // String ID because TenantID is a String

    // Find by domain (e.g., "ygn.delivery.com") if you use subdomains later
    Optional<Tenant> findByDomain(String domain);

    // Check if a tenant ID exists (e.g., before transferring a parcel)
    boolean existsByTenantId(String tenantId);
}