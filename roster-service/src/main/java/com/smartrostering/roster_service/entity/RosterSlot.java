package com.smartrostering.roster_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "roster_slot")
@Getter
@Setter
@NoArgsConstructor
public class RosterSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "roster_id", nullable = false)
    private Roster roster;

    @NotNull
    @Column(name = "shift_date", nullable = false)
    private LocalDate shiftDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "skill_id", nullable = false)
    private Long skillId;

    // Null means the slot is unfilled
    @Column(name = "employee_id")
    private Long employeeId;

    //can be null, must be >= 0
    @DecimalMin(value = "0.00")
    @Column(name = "rate_snapshot", precision = 10, scale = 2)
    private BigDecimal rateSnapshot;

    @DecimalMin(value = "0.00")
    @Column(name = "cost", precision = 12, scale = 2)
    private BigDecimal cost;

    @Column(name = "manually_edited", nullable = false)
    private boolean manuallyEdited;

}
