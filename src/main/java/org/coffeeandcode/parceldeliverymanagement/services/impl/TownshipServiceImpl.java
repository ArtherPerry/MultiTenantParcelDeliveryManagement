package org.coffeeandcode.parceldeliverymanagement.services.impl;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Township;
import org.coffeeandcode.parceldeliverymanagement.repositories.TownshipRepository;
import org.coffeeandcode.parceldeliverymanagement.services.TownshipService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TownshipServiceImpl implements TownshipService {

    private final TownshipRepository townshipRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Township> getAllActiveTownships() {
        return townshipRepository.findAllByActiveTrueOrderByCityAscNameAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getDeliveryCharge(Long townshipId) {
        return townshipRepository.findById(townshipId)
                .map(Township::getBaseDeliveryCharge)
                .orElseThrow(() -> new RuntimeException("Township not found with ID: " + townshipId));
    }

    @Override
    @Transactional
    public Township createTownship(Township township) {
        township.setTenantId("dev_default");// I will change it to real tenantId later
        // Validate duplicates
        if (townshipRepository.existsByNameAndCity(township.getName(), township.getCity())) {
            throw new RuntimeException("Township already exists in this city");
        }
        return townshipRepository.save(township);
    }

    @Override
    @Transactional
    public void updateTownshipPrice(Long townshipId, BigDecimal newPrice) {
        Township township = townshipRepository.findById(townshipId)
                .orElseThrow(() -> new RuntimeException("Township not found"));
        township.setBaseDeliveryCharge(newPrice);
        townshipRepository.save(township);
    }
}