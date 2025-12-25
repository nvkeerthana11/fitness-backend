package com.fitness.userService.dto;

import com.fitness.userService.enums.MedicalConstraint;
import com.fitness.userService.enums.UserRole;

import java.time.LocalDateTime;

public record UserResponse(

        String id,
        String keyCloakId,
        String email,
        String firstName,
        String lastName,
        Integer age,
        String gender,
        Double weightKg,
        Double heightCm,
        String fitnessGoal,
        String experienceLevel,
        MedicalConstraint medicalConstraint,
        UserRole role,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
