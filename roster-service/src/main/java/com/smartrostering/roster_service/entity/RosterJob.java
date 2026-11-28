package com.smartrostering.roster_service.entity;

import com.smartrostering.roster_service.dto.RosterInput;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "roster_job")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RosterJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "business_id", nullable = false)
    private Long businessId;

    @Column(name = "requested_by", nullable = false)
    private Long requestedBy;

    @Column(name = "week_start", nullable = false)
    private LocalDate weekStart;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String solver;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "roster_input", columnDefinition = "jsonb")
    private RosterInput rosterInput;

    @Column(name = "error_message")
    private String errorMessage;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "started_at")
    private OffsetDateTime startedAt;

    @Column(name = "finished_at")
    private OffsetDateTime finishedAt;

}
