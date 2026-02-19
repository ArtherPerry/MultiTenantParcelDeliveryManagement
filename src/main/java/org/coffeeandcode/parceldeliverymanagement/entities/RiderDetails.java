package org.coffeeandcode.parceldeliverymanagement.entities;




import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "rider_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiderDetails extends BaseEntity {

    // Link back to the Staff record
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_id", nullable = false, unique = true)
    private Staff staff;

    // --- Vehicle Info ---
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType vehicleType; // BICYCLE, MOTORCYCLE, TRUCK, VAN

    private String vehiclePlateNumber; // e.g., YGN-1234

    private String vehicleModel; // e.g., "Honda Click"

    // --- License Info ---
    private String drivingLicenseNumber;

    private LocalDate licenseExpiryDate; // System can alert if expired

    // --- Operational Info ---
    private boolean isOwnVehicle; // Does company provide it or rider?

    // For sorting logic (e.g., Van riders get large parcels)
    private Double maxLoadCapacity; // in kg
}
