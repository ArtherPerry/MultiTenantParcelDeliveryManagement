package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.RiderDetails;
import org.coffeeandcode.parceldeliverymanagement.entities.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RiderDetailsRepository extends JpaRepository<RiderDetails, Long> {

    // Link back to Staff to find the rider's details
    Optional<RiderDetails> findByStaffId(Long staffId);

    // Logistics: Find all riders with a specific vehicle type (e.g., VAN)
    // capable of carrying heavy parcels
    List<RiderDetails> findByVehicleType(VehicleType vehicleType);

    // Advanced: Find active riders with a specific vehicle
    @Query("SELECT r FROM RiderDetails r WHERE r.vehicleType = :type AND r.staff.status = 'ACTIVE'")
    List<RiderDetails> findActiveRidersByVehicle(@Param("type") VehicleType type);
}