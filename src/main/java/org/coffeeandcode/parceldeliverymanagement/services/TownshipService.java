package org.coffeeandcode.parceldeliverymanagement.services;

import org.coffeeandcode.parceldeliverymanagement.entities.Township;
import java.math.BigDecimal;
import java.util.List;

public interface TownshipService {
    // For the UI Dropdown
    List<Township> getAllActiveTownships();

    // Core Logic: Get the base price for a specific township
    BigDecimal getDeliveryCharge(Long townshipId);

    // Admin functions
    Township createTownship(Township township);
    void updateTownshipPrice(Long townshipId, BigDecimal newPrice);
}