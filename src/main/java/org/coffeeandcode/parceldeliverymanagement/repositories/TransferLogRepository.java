package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.TransferLog;
import org.coffeeandcode.parceldeliverymanagement.entities.TransferStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransferLogRepository extends JpaRepository<TransferLog, Long> {

    // Find all pending transfers sent TO my tenant
    List<TransferLog> findByToTenantIdAndStatus(String toTenantId, TransferStatus status);

    // Find history of a specific parcel
    List<TransferLog> findByParcelIdOrderBySentAtDesc(Long parcelId);
}