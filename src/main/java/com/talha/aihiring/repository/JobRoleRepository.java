package com.talha.aihiring.repository;

import com.talha.aihiring.entity.JobRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRoleRepository extends JpaRepository<JobRole, UUID> {
}
