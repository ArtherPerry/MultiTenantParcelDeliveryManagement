package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.ParcelHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParcelHistoryRepository extends JpaRepository<ParcelHistory, Long> {

    // The most important query: Get the full timeline for a specific parcel
    // Ordered by newest first (for internal view) or oldest first (for customer view)
    List<ParcelHistory> findByParcelIdOrderByCreatedAtDesc(Long parcelId);

    // Audit: Find all actions performed by a specific staff member today
    // (Useful to see "How many parcels did Rider X deliver today?")
    List<ParcelHistory> findByUpdatedByEmployeeId(String employeeId);
}