package org.coffeeandcode.parceldeliverymanagement.entities;




import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "staffs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Staff extends BaseEntity {

    // --- Link to Login (Optional, if staff has system access) ---
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    // --- Personal Information (HR) ---
    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String employeeId; // e.g., EMP-2023-001

    @Column(nullable = false)
    private String nrcNumber; // National ID

    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String primaryPhone;

    private String emergencyContactPhone; // Critical for Riders

    @Column(columnDefinition = "TEXT")
    private String currentAddress;

    // --- Employment Details ---
    @Enumerated(EnumType.STRING)
    private StaffPosition position; // MANAGER, OPERATION_STAFF, RIDER

    @Enumerated(EnumType.STRING)
    private StaffStatus status; // ACTIVE, RESIGNED, SUSPENDED, ON_LEAVE

    private LocalDate joinDate;

    private BigDecimal baseSalary; // For Payroll
}
