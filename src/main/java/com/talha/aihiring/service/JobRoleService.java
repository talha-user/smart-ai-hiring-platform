package com.talha.aihiring.service;

import com.talha.aihiring.dto.job_role.CreateJobRoleRequest;
import com.talha.aihiring.dto.job_role.JobRoleResponse;

import java.util.UUID;

public interface JobRoleService {
    UUID create(CreateJobRoleRequest request);
    JobRoleResponse getById(UUID id);
}
