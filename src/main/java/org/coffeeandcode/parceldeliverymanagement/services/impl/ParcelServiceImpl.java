package org.coffeeandcode.parceldeliverymanagement.services.impl;

import lombok.RequiredArgsConstructor;
import org.coffeeandcode.parceldeliverymanagement.entities.Merchant;
import org.coffeeandcode.parceldeliverymanagement.entities.Parcel;
import org.coffeeandcode.parceldeliverymanagement.entities.Township;
import org.coffeeandcode.parceldeliverymanagement.entities.ParcelStatus;
import org.coffeeandcode.parceldeliverymanagement.repositories.MerchantRepository;
import org.coffeeandcode.parceldeliverymanagement.repositories.ParcelRepository;
import org.coffeeandcode.parceldeliverymanagement.repositories.TownshipRepository;
import org.coffeeandcode.parceldeliverymanagement.services.ParcelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ParcelServiceImpl implements ParcelService {

    private final ParcelRepository parcelRepository;
    private final MerchantRepository merchantRepository;
    private final TownshipRepository townshipRepository;

    @Override
    @Transactional
    public Parcel createParcel(Parcel parcel, Long merchantId, Long townshipId) {
        // 1. Validate & Fetch Dependencies
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        Township township = townshipRepository.findById(townshipId)
                .orElseThrow(() -> new RuntimeException("Township not found"));

        // 2. Set Relationships
        parcel.setMerchant(merchant);
        parcel.setTownship(township);

        // 3. Auto-Calculate Price (Business Logic)
        // If user didn't manually override the price, use the Township's base price
        if (parcel.getDeliveryCharge() == null) {
            parcel.setDeliveryCharge(township.getBaseDeliveryCharge());
        }

        // 4. Generate Unique Tracking Number (e.g., T-20231025-1234)
        parcel.setTrackingNumber(generateTrackingNumber());

        // 5. Generate Barcode (Simple version)
        parcel.setBarcode(parcel.getTrackingNumber());

        // 6. Set Default Status
        parcel.setStatus(ParcelStatus.PENDING);

        // 7. Ensure Total Calculation (PrePersist handles this in Entity, but good to be explicit)
        parcel.calculateTotal();

        return parcelRepository.save(parcel);
    }

    @Override
    @Transactional(readOnly = true)
    public Parcel getParcelByTrackingNumber(String trackingNumber) {
        return parcelRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Parcel not found: " + trackingNumber));
    }

    @Override
    @Transactional
    public Parcel updateParcelStatus(String trackingNumber, ParcelStatus newStatus) {
        Parcel parcel = getParcelByTrackingNumber(trackingNumber);
        parcel.setStatus(newStatus);
        // Note: You should also create a ParcelHistory record here (we can add that next)
        return parcelRepository.save(parcel);
    }

    // Helper: Generate Format "T-yyyyMMdd-XXXX"
    private String generateTrackingNumber() {
        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String randomPart = String.format("%04d", new Random().nextInt(10000));
        return "T-" + datePart + "-" + randomPart;
    }
}