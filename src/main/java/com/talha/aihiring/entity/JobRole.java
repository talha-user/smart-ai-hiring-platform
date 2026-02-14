package com.talha.aihiring.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Table(name = "job_roles")
@Getter
@Setter
@NoArgsConstructor
public class JobRole {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String title;

    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "JSONB")
    private JsonNode requiredSkills;

    private String experienceLevel;

    private String description;
}
