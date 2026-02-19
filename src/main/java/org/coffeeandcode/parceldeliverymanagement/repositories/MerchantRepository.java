package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.Merchant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {

    // Find by the unique merchant code (e.g., "MER-001")
    Optional<Merchant> findByMerchantCode(String merchantCode);

    // Find by email (for login/lookup)
    Optional<Merchant> findByEmail(String email);

    // Search merchants by name or phone (for Admin autocomplete)
    Page<Merchant> findByNameContainingOrPrimaryPhoneContaining(String name, String phone, Pageable pageable);
}