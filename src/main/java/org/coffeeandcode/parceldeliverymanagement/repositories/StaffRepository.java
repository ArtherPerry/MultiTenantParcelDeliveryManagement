package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.Staff;
import org.coffeeandcode.parceldeliverymanagement.entities.StaffPosition;
import org.coffeeandcode.parceldeliverymanagement.entities.StaffStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    // Login: Find staff by the User account
    Optional<Staff> findByUserId(Long userId);

    // HR: Find by Employee ID
    Optional<Staff> findByEmployeeId(String employeeId);

    // Operations: Find active riders to populate the "Assign Rider" dropdown
    List<Staff> findByPositionAndStatus(StaffPosition position, StaffStatus status);
}