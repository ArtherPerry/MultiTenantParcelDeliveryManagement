package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.Township;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TownshipRepository extends JpaRepository<Township, Long> {

    // Used for the UI Dropdown: "Select Township"
    // Sorts by City first (e.g., Yangon -> Mandalay), then by Name
    List<Township> findAllByActiveTrueOrderByCityAscNameAsc();

    // Used to validate inputs (e.g., preventing duplicate names in the same city)
    boolean existsByNameAndCity(String name, String city);

    // Find a specific township to get its price
    Optional<Township> findByNameAndCity(String name, String city);
}