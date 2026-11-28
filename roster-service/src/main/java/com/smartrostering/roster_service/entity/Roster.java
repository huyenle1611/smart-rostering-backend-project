package com.smartrostering.roster_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

// Use @Getter/@Setter instead of @Data: @Data generates equals/hashCode/toString
// over the bidirectional slots relationship, which can recurse forever.
@Entity
@Table(name = "roster")
@Getter
@Setter
@NoArgsConstructor
public class Roster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each roster is produced by exactly one roster job
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false, unique = true)
    private RosterJob job;

    @Column(name = "business_id", nullable = false)
    private Long businessId;

    @Column(name = "week_start", nullable = false)
    private LocalDate weekStart;

    @Column(nullable = false)
    private String status;

    @Column(name = "total_cost", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalCost = BigDecimal.ZERO;

    @Column(name = "total_hours", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalHours = BigDecimal.ZERO;

    @Column(name = "unfilled_count", nullable = false)
    private Integer unfilledCount = 0;

    @Column(name = "preference_score", precision = 10, scale = 2)
    private BigDecimal preferenceScore;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    // Automatically saves or deletes the roster's slots when the roster is saved or deleted
    // Deletes a slot from the database when it is removed from the roster
    @OneToMany(
            mappedBy = "roster",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<RosterSlot> slots = new ArrayList<>();

    // Keeps both sides of the relationship in sync
    public void addSlot(RosterSlot slot) {
        slots.add(slot);
        slot.setRoster(this);
    }

    public void removeSlot(RosterSlot slot) {
        slots.remove(slot);
        slot.setRoster(null);
    }
}
