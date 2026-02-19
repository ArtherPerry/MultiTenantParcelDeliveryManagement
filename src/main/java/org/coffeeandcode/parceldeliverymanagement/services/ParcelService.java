package org.coffeeandcode.parceldeliverymanagement.services;

import org.coffeeandcode.parceldeliverymanagement.entities.Parcel;
import org.coffeeandcode.parceldeliverymanagement.entities.ParcelStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ParcelService {

    // Core: Create new parcel (generates Tracking ID + calculates Price)
    Parcel createParcel(Parcel parcel, Long merchantId, Long townshipId);

    // Read
    Parcel getParcelByTrackingNumber(String trackingNumber);

    // Updates
    Parcel updateParcelStatus(String trackingNumber, ParcelStatus newStatus);
}