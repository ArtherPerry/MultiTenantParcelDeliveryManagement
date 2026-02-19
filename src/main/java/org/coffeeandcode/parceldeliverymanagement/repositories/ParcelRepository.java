package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.Parcel;
import org.coffeeandcode.parceldeliverymanagement.entities.ParcelStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParcelRepository extends JpaRepository<Parcel, Long> {

    // 1. Core Search
    Optional<Parcel> findByTrackingNumber(String trackingNumber);
    Optional<Parcel> findByBarcode(String barcode);

    // 2. Rider App: "My Active Jobs"
    // Shows parcels assigned to a specific staff member
    List<Parcel> findByAssignedRiderIdAndStatus(Long staffId, ParcelStatus status);

    // 3. Multi-Tenant: "Incoming Parcels" (e.g., Mandalay viewing parcels sent from Yangon)
    // We check if the parcel is targeting MY tenant ID but hasn't been accepted yet
    @Query("SELECT p FROM Parcel p WHERE p.targetTenantId = :myTenantId AND p.tenantId != :myTenantId")
    List<Parcel> findIncomingParcels(@Param("myTenantId") String myTenantId);

    // 4. Origin Tracking: "Parcels I sent away"
    // Allows Yangon to track a parcel even after it is transferred to Mandalay
    List<Parcel> findByOriginTenantId(String originTenantId);

    // 5. Merchant Portal
    Page<Parcel> findByMerchantId(Long merchantId, Pageable pageable);
}