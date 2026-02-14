package com.talha.aihiring.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "interviews")
@Getter
@Setter
@NoArgsConstructor
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private User user;

    @ManyToOne
    private JobRole jobRole;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Double finalScore;

    private String strategy; //GAP | MIXED | DEPTH

    private long matchPercentage;

    private String finalDecision; // SHORTLIST | HOLD | REJECT

    private String confidence;

    @Lob
    private String recruiterSummary;

    @Lob
    private String improvementPlan;

    @Lob
    private String missingSkills;

    public enum Status{
        CREATED,
        IN_PROGRESS,
        COMPLETED
    }
}
